const app = document.getElementById('app');
const timerDisplay = document.getElementById('timerDisplay');
const ringProgress = document.getElementById('ringProgress');
const startPauseBtn = document.getElementById('startPauseBtn');
const resetBtn = document.getElementById('resetBtn');
const sessionCountEl = document.getElementById('sessionCount');
const modeButtons = document.querySelectorAll('.mode-btn');
const taskForm = document.getElementById('taskForm');
const taskInput = document.getElementById('taskInput');
const taskList = document.getElementById('taskList');

const RING_CIRCUMFERENCE = 2 * Math.PI * 90;
ringProgress.style.strokeDasharray = RING_CIRCUMFERENCE;

const state = {
  mode: 'work',
  minutesByMode: { work: 25, short: 5, long: 15 },
  secondsLeft: 25 * 60,
  totalSeconds: 25 * 60,
  running: false,
  intervalId: null,
  sessionCount: Number(localStorage.getItem('pomodoro_sessions') || 0),
};

sessionCountEl.textContent = state.sessionCount;

function formatTime(totalSeconds) {
  const m = Math.floor(totalSeconds / 60).toString().padStart(2, '0');
  const s = Math.floor(totalSeconds % 60).toString().padStart(2, '0');
  return `${m}:${s}`;
}

function updateDisplay() {
  timerDisplay.textContent = formatTime(state.secondsLeft);
  const progress = state.secondsLeft / state.totalSeconds;
  ringProgress.style.strokeDashoffset = RING_CIRCUMFERENCE * (1 - progress);
  document.title = `${formatTime(state.secondsLeft)} - Pomodoro`;
}

function setMode(mode, { autoStart = false } = {}) {
  state.mode = mode;
  app.dataset.mode = mode;
  const minutes = state.minutesByMode[mode];
  state.totalSeconds = minutes * 60;
  state.secondsLeft = minutes * 60;
  modeButtons.forEach(btn => btn.classList.toggle('active', btn.dataset.mode === mode));
  updateDisplay();
  pauseTimer();
  if (autoStart) startTimer();
}

function tick() {
  if (state.secondsLeft <= 0) {
    completeSession();
    return;
  }
  state.secondsLeft -= 1;
  updateDisplay();
}

function startTimer() {
  if (state.running) return;
  state.running = true;
  startPauseBtn.textContent = 'Pausar';
  state.intervalId = setInterval(tick, 1000);
}

function pauseTimer() {
  state.running = false;
  startPauseBtn.textContent = 'Iniciar';
  clearInterval(state.intervalId);
}

function toggleTimer() {
  if (state.running) {
    pauseTimer();
  } else {
    startTimer();
  }
}

function resetTimer() {
  pauseTimer();
  state.secondsLeft = state.totalSeconds;
  updateDisplay();
}

function playChime() {
  try {
    const ctx = new (window.AudioContext || window.webkitAudioContext)();
    const now = ctx.currentTime;
    [523.25, 659.25, 783.99].forEach((freq, i) => {
      const osc = ctx.createOscillator();
      const gain = ctx.createGain();
      osc.type = 'sine';
      osc.frequency.value = freq;
      gain.gain.setValueAtTime(0, now + i * 0.15);
      gain.gain.linearRampToValueAtTime(0.25, now + i * 0.15 + 0.02);
      gain.gain.exponentialRampToValueAtTime(0.001, now + i * 0.15 + 0.5);
      osc.connect(gain).connect(ctx.destination);
      osc.start(now + i * 0.15);
      osc.stop(now + i * 0.15 + 0.5);
    });
  } catch (e) { /* audio unavailable */ }
}

function completeSession() {
  pauseTimer();
  state.secondsLeft = 0;
  updateDisplay();
  playChime();

  if (state.mode === 'work') {
    state.sessionCount += 1;
    localStorage.setItem('pomodoro_sessions', state.sessionCount);
    sessionCountEl.textContent = state.sessionCount;
    const nextMode = state.sessionCount % 4 === 0 ? 'long' : 'short';
    setMode(nextMode, { autoStart: true });
  } else {
    setMode('work', { autoStart: true });
  }
}

startPauseBtn.addEventListener('click', toggleTimer);
resetBtn.addEventListener('click', resetTimer);

modeButtons.forEach(btn => {
  btn.addEventListener('click', () => setMode(btn.dataset.mode));
});

updateDisplay();

// --- Tasks ---
let tasks = JSON.parse(localStorage.getItem('pomodoro_tasks') || '[]');

function saveTasks() {
  localStorage.setItem('pomodoro_tasks', JSON.stringify(tasks));
}

function renderTasks() {
  taskList.innerHTML = '';
  tasks.forEach(task => {
    const li = document.createElement('li');
    li.className = task.done ? 'done' : '';

    const checkbox = document.createElement('input');
    checkbox.type = 'checkbox';
    checkbox.checked = task.done;
    checkbox.addEventListener('change', () => {
      task.done = checkbox.checked;
      saveTasks();
      renderTasks();
    });

    const text = document.createElement('span');
    text.className = 'task-text';
    text.textContent = task.text;

    const removeBtn = document.createElement('button');
    removeBtn.className = 'task-remove';
    removeBtn.textContent = '✕';
    removeBtn.addEventListener('click', () => {
      tasks = tasks.filter(t => t.id !== task.id);
      saveTasks();
      renderTasks();
    });

    li.append(checkbox, text, removeBtn);
    taskList.appendChild(li);
  });
}

taskForm.addEventListener('submit', (e) => {
  e.preventDefault();
  const text = taskInput.value.trim();
  if (!text) return;
  tasks.push({ id: Date.now(), text, done: false });
  taskInput.value = '';
  saveTasks();
  renderTasks();
});

renderTasks();
