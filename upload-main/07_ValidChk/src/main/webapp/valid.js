// 검사로직 정리하기 (lib라이브러리화 시킬거다)
//json, cos, ojdbc....


//일반적으로 유효성 검사하는 것들
//함수형태로 정리해서 필요할때 사이트마다 맞춰쓰게 


//문제가 있으면 true, 없으면 false 

//<input>을 넣으면 .. 
//거기에 글자가 없으면 true, 글자가 있으면 문제가 없는거니까 false 


function isEmpty(input) {
    return !input.value;
}



// <input>, 글자 수를  넣으면 ,, 
//그 글자수 보다 적으면 true , 아니면 false 
function lessThan(input, len) {
    return input.value.length < len;
}


//<input>을 넣어서
//값이 숫자가 아니면 true, 아니면 false 


//input : 123 넣었을때가정
//input : asd를 넣었다고 가정 

function isNotNumber(input) {
    return isNaN(input.value);
}




//test
//비번파트

//<input> 2개 넣으면 비번확인
//내용이 다르면 true 같으면 false 

function notEquals(input1, input2) {
    return input1.value != input2.value;
}


//<input>을 넣으면
// 한글 / 특수문자를 넣으면 true (문제다), 아니면 false 

//id, email @._

function containKR(input) {
    let ok = "qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM@._";

    for (let i = 0;i < input.value.length; i++) {
        if (ok.indexOf(input.value[i]) == -1) {
            return true; // 허용 안된 문자 있음
        }
    }
    // 문제 없음
}

//<input> 문자열 세트를 넣으면
// 그 세트가 포함이 안되어잇으면 true 

//비밀번호 (대문자 숫자 소문자 이런거 포함해라)

//input : ASD
//input : i1ASD


//set : 123456789 // > 숫자를 반드시 포함하라는 의미로 사용예정 
//set : QWER......... // > 대문자를 반드시 포함하라는 의미로 사용예정


function notContains(input, set) {
    for (let i = 0;i < set.length;i++) {
        if (input.value.indexOf(set[i]) != -1) {
            return false; // 
        }
    }
    return true; // 
}
//<input>을 넣으면 제한하고싶은 확장자를 지정
//그 파일이 아니면 true (문제입니다), 맞으면 false 

//jpg, png, gif, jped .. 등등 
//mp4 x 
function isNotType(input, type) {
    type = "." + type; //.jpg
    return input.value.indexOf(type) == -1;
}












