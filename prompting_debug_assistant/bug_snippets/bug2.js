let age = 15;
console.log(`This is you age ${age} let's see can you buy an alcohol or not`)
console.log("Now you will go through a check")
let allowed;
if( age <= 21){
	console.log("You are old enough to buy alcohol")
	allowed = true
}else{
	console.log("I guess you are under 18, so u can't buy it yet. It is not allowed")
	allowed = false
}
