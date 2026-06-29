fun main(){
    var x=111
    var y= 222

    println(add(x, y))
    println(sub(x, y))
    println(multiply(x, y))
    println(divide(x, y))
}
fun add(x:Int,y:Int):Int{
    return x+y
}
fun sub(x:Int,y:Int):Int{
    return x-y
}
fun multiply(x:Int,y:Int):Int {
    return x*y
}
fun divide(x:Int,y:Int):Int {
    return x/y
}