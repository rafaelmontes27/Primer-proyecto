let canvas = document.getElementById("lienzo");
let ctx = canvas.getContext("2d");

function dibujar(){
  let n = document.getElementById("porciones").value;
  let angulo = (2*Math.PI)/n;

  ctx.clearRect(0,0,300,300);

  for(let i=0;i<n;i++){
    ctx.beginPath();
    ctx.moveTo(150,150);
    ctx.arc(150,150,140,i*angulo,(i+1)*angulo);
    ctx.closePath();

    ctx.fillStyle = `hsl(${i*40},70%,50%)`;
    ctx.fill();

    ctx.strokeStyle = "black";
    ctx.stroke();
  }

  document.getElementById("info").innerText =
    "Cada porción mide: " + (360/n).toFixed(2) + "°";
}

// iniciar
dibujar();