function call() {

    const i1El = document.querySelector("#i1");
    const i2El = document.querySelector("#i2");
    const i3El = document.querySelector("#i3");
    const i4El = document.querySelector("#i4");
    const i5El = document.querySelector("#i5");
    const i6El = document.querySelector("#i6");

    if (isEmpty(i1El) || lessThan(i1El, 5) || containKR(i1El)) {
        alert('필수입력입니다!');
        i1El.focus();
        return;
    }



    if (lessThan(i2El, 3)) {
        alert('글자수 오류입니다');
        i2El.focus();
        return;
    }
	
	if (
	        lessThan(i3El, 5) ||
	        notContains(i3El, "1234567890") ||
	        notContains(i3El, "QWERTYUIOPASDFGHJKLZXCVBNM")
	    ) {
	        alert('비번 조합 오류');
	        i3El.focus();
	        return;
	    }

    if (notEquals(i3El, i4El)) {
        alert('비번 재확인 오류~!!! ');
        i3El.value = "";
        i4El.value = "";
        i3El.focus();
        return;
    }

    if (isNotNumber(i5El) || isEmpty(i5El)) {
        alert('숫자 입력창 에러!');
        i5El.focus();
        return;
    }




    if (isNotType(i6El, "jpg")
        && isNotType(i6El, "png")) {
        alert("파일 형식 오류")
        i6El.value = "";
        return;
    }




    document.querySelector("#myForm").submit();
}