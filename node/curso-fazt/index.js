const names = ["Ana", "Luis", "Marta"];

for (let i = 0; i < names.length; i++) {
  console.log(names[i]);
}

function showUserInfo(userName, userAge) {
  return `El usuario es ${userName}, la edad del usuario es ${userAge}`;
}

console.log(showUserInfo("Joe", 30));
console.log(showUserInfo("Maria", 40));
