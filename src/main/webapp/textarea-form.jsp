<!DOCTYPE html>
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

    <script src="/js/textarea-validator.js"></script>
</body>
</html>