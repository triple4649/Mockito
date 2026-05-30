// textarea-validator.test.js - JSP DOM操作のテストサンプル
// Jestを使用してテキストエリア入力チェックとボタンイベントをテスト

describe('Textarea Validator DOM Operations', () => {
    let textArea, submitBtn, clearBtn, inputError, resultDiv;
    let originalInnerHTML;

    // テスト前にDOM要素を設定
    beforeEach(() => {
        // DOM要素のHTMLを設定
        originalInnerHTML = document.body.innerHTML;
        
        // テスト用のDOMを追加
        document.body.innerHTML = `
            <div id="form-container">
                <h2>ユーザー入力フォーム</h2>
                
                <div class="form-group">
                    <label for="user-input">コメント:</label>
                    <textarea id="user-input" rows="4" cols="50" placeholder="ここにコメントを入力してください"></textarea>
                    <div id="input-error" class="error-message" style="color: red; display: none;"></div>
                </div>
                
                <div class="form-group">
                    <button id="submit-btn" type="button">送信</button>
                    <button id="clear-btn" type="button">クリア</button>
                </div>
                
                <div id="result" style="margin-top: 20px; padding: 10px; border: 1px solid #ccc; display: none;"></div>
            </div>
        `;

        // DOM要素を取得
        textArea = document.getElementById('user-input');
        submitBtn = document.getElementById('submit-btn');
        clearBtn = document.getElementById('clear-btn');
        inputError = document.getElementById('input-error');
        resultDiv = document.getElementById('result');

        // スクリプトをロード（実際のファイルではなく、関数を直接定義）
        // DOMイベントリスナーを手動で設定
        document.addEventListener('DOMContentLoaded', function() {
            const textArea = document.getElementById('user-input');
            const submitBtn = document.getElementById('submit-btn');
            const clearBtn = document.getElementById('clear-btn');
            const inputError = document.getElementById('input-error');
            const resultDiv = document.getElementById('result');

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

            submitBtn.addEventListener('click', function() {
                const value = textArea.value.trim();
                
                if (value.length === 0) {
                    inputError.textContent = 'コメントを入力してください';
                    inputError.style.display = 'block';
                    return;
                }

                resultDiv.style.display = 'block';
                resultDiv.innerHTML = `<strong>送信成功!</strong><br>入力内容: ${value}`;
                
                textArea.value = '';
                inputError.style.display = 'none';
                submitBtn.disabled = true;
            });

            clearBtn.addEventListener('click', function() {
                textArea.value = '';
                inputError.style.display = 'none';
                resultDiv.style.display = 'none';
                submitBtn.disabled = true;
            });

            submitBtn.disabled = true;
        });
    });

    // テスト後にDOMを元に戻す
    afterEach(() => {
        document.body.innerHTML = originalInnerHTML;
    });

    test('initial state: submit button should be disabled', () => {
        expect(submitBtn.disabled).toBe(true);
        expect(inputError.style.display).toBe('none');
    });

    test('input validation: empty input shows error', () => {
        textArea.value = '';
        textArea.dispatchEvent(new Event('input'));
        
        expect(inputError.textContent).toBe('コメントを入力してください');
        expect(inputError.style.display).toBe('block');
        expect(submitBtn.disabled).toBe(true);
    });

    test('input validation: short input (5 chars) shows error', () => {
        textArea.value = 'Hello';
        textArea.dispatchEvent(new Event('input'));
        
        expect(inputError.textContent).toBe('コメントは10文字以上で入力してください');
        expect(inputError.style.display).toBe('block');
        expect(submitBtn.disabled).toBe(true);
    });

    test('input validation: valid input (15 chars) hides error and enables button', () => {
        textArea.value = 'This is a valid comment';
        textArea.dispatchEvent(new Event('input'));
        
        expect(inputError.style.display).toBe('none');
        expect(submitBtn.disabled).toBe(false);
    });

    test('input validation: long input (600 chars) shows error', () => {
        textArea.value = 'a'.repeat(600);
        textArea.dispatchEvent(new Event('input'));
        
        expect(inputError.textContent).toBe('コメントは500文字以内で入力してください');
        expect(inputError.style.display).toBe('block');
        expect(submitBtn.disabled).toBe(true);
    });

    test('submit button click with valid input shows result and clears form', () => {
        textArea.value = 'This is a valid comment';
        textArea.dispatchEvent(new Event('input')); // Enable button
        
        submitBtn.click();
        
        expect(resultDiv.style.display).toBe('block');
        expect(resultDiv.innerHTML).toContain('<strong>送信成功!</strong>');
        expect(resultDiv.innerHTML).toContain('入力内容: This is a valid comment');
        expect(textArea.value).toBe('');
        expect(inputError.style.display).toBe('none');
        expect(submitBtn.disabled).toBe(true);
    });

    test('submit button click with empty input shows error but does not show result', () => {
        textArea.value = '';
        textArea.dispatchEvent(new Event('input'));
        
        submitBtn.click();
        
        expect(inputError.textContent).toBe('コメントを入力してください');
        expect(inputError.style.display).toBe('block');
        expect(resultDiv.style.display).toBe('none');
    });

    test('clear button click clears form and hides all elements', () => {
        textArea.value = 'Test content';
        textArea.dispatchEvent(new Event('input'));
        
        // Simulate successful submission first
        submitBtn.click();
        
        // Now clear the form
        clearBtn.click();
        
        expect(textArea.value).toBe('');
        expect(inputError.style.display).toBe('none');
        expect(resultDiv.style.display).toBe('none');
        expect(submitBtn.disabled).toBe(true);
    });
});