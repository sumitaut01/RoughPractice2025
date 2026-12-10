//package basics.MISC;
//
//import org.jetbrains.annotations.Contract;
//
/**
 * Notes-only (fully commented out) example of JetBrains' {@code @Contract} annotation,
 * which tells IntelliJ that a null argument yields false. It improves IDE static analysis
 * and has no runtime effect. Not compiled as-is.
 */
//public class ContractDemo {
//
//
//    @Contract("null -> false")
//    public boolean isValid(String value) {
//        return value != null && !value.isEmpty();
//    }
//
//    /*
//    This tells IntelliJ:
//
//If input is null, return value will always be false.
//     */
//
//    /*
//    @Contract helps IntelliJ perform smarter static analysis. It usually has no runtime effect.
//     */
//
//}
