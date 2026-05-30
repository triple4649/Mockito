// setup-dom.js - Jest DOM環境のセットアップ
// JSPページのDOM操作をテストするための環境設定

// jsdomでDOM要素を作成
const { JSDOM } = require('jsdom');

// テスト用のHTMLを定義
const dom = new JSDOM(`<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>テキストエリア入力チェックサンプル</title>
</head>
<body>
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
</body>
</html>`);

// globalオブジェクトにDOM要素を設定
global.document = dom.window.document;
global.window = dom.window;
global.navigator = { userAgent: 'node.js' };

// テストで使用するDOM要素をグローバルに追加（オプション）
global.textArea = document.getElementById('user-input');
global.submitBtn = document.getElementById('submit-btn');
global.clearBtn = document.getElementById('clear-btn');
global.inputError = document.getElementById('input-error');
global.resultDiv = document.getElementById('result');

// テスト用のイベントを追加
Object.defineProperty(document, 'readyState', {
    get: () => 'complete'
});

// DOMContentLoadedイベントを発火
const event = new Event('DOMContentLoaded');
document.dispatchEvent(event);