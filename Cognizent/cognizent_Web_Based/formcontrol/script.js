function submit(){
    let name=document.querySelectorAll("#name").values.trim();
    let email=document.querySelector("#email").values.trim();

    let error=document.querySelector("#emailError");
    let p=document.querySelector("#result");


    if(name.values.length<2){
        alert("name length is less then 2");
        return;
    }
     if(!isValidemail(email)){
                error.textContent="Please enter valid  email adress";
                return;

    }else {
        p.textContent = "Form submitted successfully!";
    }
}