const textinput=document.querySelector("#textinput");
const counter=document.querySelector(".counter");

textinput.addEventListener("input",()=>{
    counter.textContent=textinput.value.length+"/200";
})