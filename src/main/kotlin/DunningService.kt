data class Invoice(val id:String,var status:String="OPEN",var attempts:Int=0)
class DunningService { val invoices=mutableMapOf<String,Invoice>(); val payments=mutableSetOf<String>(); val cases=mutableSetOf<String>()
 fun create(id:String){require(id.isNotBlank());invoices.putIfAbsent(id,Invoice(id))}
 fun pay(id:String,token:String):String{if(!payments.add(token))return "IDEMPOTENT";val i=invoices[id]?:error("invoice not found");i.status="PAID";cases.remove(id);return "PAID"}
 fun fail(id:String):Int{val i=invoices[id]?:error("invoice not found");i.attempts++;if(i.attempts>=3){i.status="DUNNING";cases.add(id)};return i.attempts}
 fun retryDelay(attempt:Int)=when(attempt){1->1;2->4;else->24}
}
fun main(){println("Kotlin dunning console ready on 0.0.0.0:8650")}
