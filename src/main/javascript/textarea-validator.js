// textarea-validator.js - DOM操作と入力検証のサンプル
// JSPページ内のテキストエリアとボタンのイベント処理を担当

document.addEventListener('DOMContentLoaded', function() {
    const textArea = document.getElementById('user-input');
    const submitBtn = document.getElementById('submit-btn');
    const clearBtn = document.getElementById('clear-btn');
    const inputError = document.getElementById('input-error');
    const resultDiv = document.getElementById('result');

    // テキストエリアの入力検証（リアルタイム）
    textArea.addEventListener('input', function() {
        const value = this.value.trim();
        
        if (value.length === 0) {
            inputError.textContent = 'コメントを入力してください';
            inputError.style.display = 'block';
            submitBtn.disabled = true;
        } else if (value.length < 10) {
            inputError.textContent = 'コメントは10文字以上で入力してください';
            inputError.style.display = 'block';
            submitBtn.disabled = true;
        } else if (value.length > 500) {
            inputError.textContent = 'コメントは500文字以内で入力してください';
            inputError.style.display = 'block';
            submitBtn.disabled = true;
        } else {
            inputError.style.display = 'none';
            submitBtn.disabled = false;
        }
    });

    // 送信ボタンのクリックイベント
    submitBtn.addEventListener('click', function() {
        const value = textArea.value.trim();
        
        if (value.length === 0) {
            inputError.textContent = 'コメントを入力してください';
            inputError.style.display = 'block';
            return;
        }

        // 成功時の処理
        resultDiv.style.display = 'block';
        resultDiv.innerHTML = `<strong>送信成功!</strong><br>入力内容: ${value}`;
        
        // フォームをクリア
        textArea.value = '';
        inputError.style.display = 'none';
        submitBtn.disabled = true;
    });

    // クリアボタンのクリックイベント
    clearBtn.addEventListener('click', function() {
        textArea.value = '';
        inputError.style.display = 'none';
        resultDiv.style.display = 'none';
        submitBtn.disabled = true;
    });

    // 初期状態で送信ボタンを無効化
    submitBtn.disabled = true;
});