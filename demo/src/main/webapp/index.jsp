<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>おみくじ</title>

    <style>
        body {
            background: linear-gradient(#fff8f0, #ffeaea);
            font-family: "Hiragino Mincho Pro", serif;
            text-align: center;
            padding-top: 80px;
        }

        h1 {
            color: #b30000;
            font-size: 34px;
            margin-bottom: 40px;
            text-shadow: 2px 2px 5px rgba(0,0,0,0.2);
        }

        /* 박스 */
        .box {
            background: white;
            border: 4px solid #b30000;
            border-radius: 15px;
            padding: 40px 30px;
            width: 340px;
            margin: auto;
            box-shadow: 0 15px 30px rgba(0,0,0,0.2);
            position: relative;
        }

        /* 흔들기 애니메이션 */
        @keyframes shake {
            0% { transform: rotate(0); }
            25% { transform: rotate(3deg); }
            50% { transform: rotate(-3deg); }
            75% { transform: rotate(2deg); }
            100% { transform: rotate(0); }
        }

        .shake {
            animation: shake 0.5s infinite;
        }

        /* 종이 */
        .paper {
            margin-top: 20px;
            background: #fffdf5;
            border: 2px dashed #b30000;
            border-radius: 10px;
            padding: 20px;
            transform: scaleY(0);
            transform-origin: top;
            transition: 0.5s;
        }

        .paper.show {
            transform: scaleY(1);
        }

        /* 결과 텍스트 */
        .result {
            font-size: 20px;
            font-weight: bold;
            color: #222;
            line-height: 1.6;
            opacity: 0;
            transition: 0.5s;
        }

        .result.show {
            opacity: 1;
        }

        /* 버튼 */
        button {
            background: #b30000;
            border: none;
            padding: 15px 30px;
            border-radius: 50px;
            font-size: 18px;
            color: white;
            cursor: pointer;
            margin-top: 20px;
            transition: 0.2s;
        }

        button:hover {
            background: #800000;
            transform: scale(1.05);
        }

        .emoji {
            font-size: 45px;
            transition: 0.3s;
        }
    </style>

</head>
<body>

<h1>⛩ おみくじ ⛩</h1>

<div class="box" id="box">
    <div class="emoji" id="emoji">🎐</div>

    <button onclick="draw()" id="drawBtn">引く！</button>
    <button onclick="reset()" id="resetBtn" style="display:none;">もう一回</button>

    <div class="paper" id="paper">
        <div class="result" id="result"></div>
    </div>
</div>

<script>
    const fortunes = [
        "🌸 大吉：最高の日！全部うまくいく！",
        "🌸 大吉：願いが叶う！",
        "🌸 大吉：恋愛大成功！",
        "🌸 大吉：金運爆上がり！",
        "🌸 大吉：挑戦すると成功！",

        "🍀 中吉：いい流れ来てる",
        "🍀 中吉：努力が報われる",
        "🍀 中吉：出会いあり",
        "🍀 中吉：穏やかな幸せ",
        "🍀 中吉：少し勇気を出して",

        "✨ 小吉：小さなラッキー",
        "✨ 小吉：笑顔で過ごそう",
        "✨ 小吉：焦らないで",
        "✨ 小吉：優しさが鍵",
        "✨ 小吉：リラックス大事",

        "🌙 末吉：のんびりいこう",
        "🌙 末吉：無理しない",
        "🌙 末吉：慎重に",
        "🌙 末吉：控えめが吉",
        "🌙 末吉：準備の日",

        "💧 凶：注意の日",
        "💧 凶：焦り禁止",
        "💧 凶：トラブル注意",
        "💧 凶：休もう",
        "💧 凶：慎重第一",

        "💀 大凶：今日は静かに",
        "💀 大凶：無理NG",
        "💀 大凶：新しいことNG",
        "💀 大凶：人間関係注意",
        "💀 大凶：早く寝る",

        "💖 恋愛：運命の出会い",
        "💖 恋愛：進展あり",
        "💖 恋愛：連絡してみて",
        "💖 恋愛：笑顔が鍵",
        "💖 恋愛：チャンス近い",

        "🎁 ラッキー：プレゼントあり",
        "🎁 ラッキー：いい知らせ",
        "🎁 ラッキー：サプライズ",
        "🎁 ラッキー：くじ運UP",
        "🎁 ラッキー：ツイてる"
    ];

    const emojis = ["🎐","⛩","🌸","🦊","🍡","🎎"];

    function draw() {
        const box = document.getElementById("box");
        const paper = document.getElementById("paper");
        const result = document.getElementById("result");
        const emoji = document.getElementById("emoji");

        // 흔들기 시작
        box.classList.add("shake");

        // 버튼 숨김
        document.getElementById("drawBtn").style.display = "none";

        setTimeout(() => {
            // 흔들기 끝
            box.classList.remove("shake");

            let randomFortune = fortunes[Math.floor(Math.random() * fortunes.length)];
            let randomEmoji = emojis[Math.floor(Math.random() * emojis.length)];

            emoji.innerText = randomEmoji;

            // 종이 펼치기
            paper.classList.add("show");

            setTimeout(() => {
                result.innerText = randomFortune;
                result.classList.add("show");
            }, 300);

            // 다시하기 버튼
            document.getElementById("resetBtn").style.display = "inline-block";

        }, 1500);
    }

    function reset() {
        document.getElementById("paper").classList.remove("show");
        document.getElementById("result").classList.remove("show");
        document.getElementById("result").innerText = "";
        document.getElementById("drawBtn").style.display = "inline-block";
        document.getElementById("resetBtn").style.display = "none";
    }
</script>

</body>
</html>