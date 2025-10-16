let gameState = null;

document.addEventListener('DOMContentLoaded', function () {
    initializeGame();
    setupEventListeners();
});

function initializeGame() {
    updateDisplay();
}

function setupEventListeners() {
    // 键盘事件监听
    document.addEventListener('keydown', function (event) {
        if (gameState && !gameState.gameOver) {
            switch (event.key) {
                case 'ArrowLeft':
                case 'a':
                case 'A':
                    event.preventDefault();
                    move('left');
                    break;
                case 'ArrowRight':
                case 'd':
                case 'D':
                    event.preventDefault();
                    move('right');
                    break;
                case 'ArrowUp':
                case 'w':
                case 'W':
                    event.preventDefault();
                    move('up');
                    break;
                case 'ArrowDown':
                case 's':
                case 'S':
                    event.preventDefault();
                    move('down');
                    break;
            }
        }
    });

    // 触摸事件监听
    let startX, startY;
    const gameBoard = document.getElementById('game-board');

    gameBoard.addEventListener('touchstart', function (event) {
        startX = event.touches[0].clientX;
        startY = event.touches[0].clientY;
    });

    gameBoard.addEventListener('touchend', function (event) {
        if (!startX || !startY) return;

        const endX = event.changedTouches[0].clientX;
        const endY = event.changedTouches[0].clientY;

        const diffX = startX - endX;
        const diffY = startY - endY;

        if (Math.abs(diffX) > Math.abs(diffY)) {
            // 水平滑动
            if (diffX > 50) {
                move('left');
            } else if (diffX < -50) {
                move('right');
            }
        } else {
            // 垂直滑动
            if (diffY > 50) {
                move('up');
            } else if (diffY < -50) {
                move('down');
            }
        }

        startX = null;
        startY = null;
    });
}

function move(direction) {
    if (!gameState || gameState.gameOver) return;

    fetch('/move', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: 'direction=' + direction
    })
        .then(response => response.json())
        .then(data => {
            gameState = data;
            updateDisplay();
            checkGameStatus();
        })
        .catch(error => {
            console.error('移动失败:', error);
        });
}

function newGame() {
    fetch('/newgame', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        }
    })
        .then(response => response.json())
        .then(data => {
            gameState = data;
            updateDisplay();
            hideMessage();
        })
        .catch(error => {
            console.error('新游戏失败:', error);
        });
}

function updateDisplay() {
    if (!gameState) return;

    // 更新分数
    document.getElementById('score').textContent = gameState.score;

    // 更新游戏板
    const gameBoard = document.getElementById('game-board');
    const gridContainer = gameBoard.querySelector('.grid-container');

    // 清空现有内容
    gridContainer.innerHTML = '';

    // 创建新的网格
    for (let i = 0; i < 4; i++) {
        const row = document.createElement('div');
        row.className = 'grid-row';

        for (let j = 0; j < 4; j++) {
            const cell = document.createElement('div');
            cell.className = 'grid-cell';

            const value = gameState.board[i][j];
            if (value !== 0) {
                cell.classList.add('tile-' + value);
                cell.textContent = value;
            }

            row.appendChild(cell);
        }

        gridContainer.appendChild(row);
    }
}

function checkGameStatus() {
    if (!gameState) return;

    if (gameState.won) {
        showMessage('恭喜！你达到了2048！', true);
    } else if (gameState.gameOver) {
        showMessage('游戏结束！', false);
    }
}

function showMessage(text, isWin) {
    const messageDiv = document.getElementById('game-message');
    const messageText = document.getElementById('message-text');
    const messageButton = document.getElementById('message-button');

    messageText.textContent = text;
    messageButton.style.display = isWin ? 'none' : 'inline-block';
    messageDiv.classList.add('show');
}

function hideMessage() {
    const messageDiv = document.getElementById('game-message');
    messageDiv.classList.remove('show');
}

// 防止页面滚动
document.addEventListener('keydown', function (event) {
    if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight', 'w', 'a', 's', 'd'].includes(event.key)) {
        event.preventDefault();
    }
});
