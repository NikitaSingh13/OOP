package ExceptionHandling;
/*
 * 1) final : variable(constant, always initialized and fixed)
 *          Method (can't override)
 *          class (can't be inherited)
 * 
 *| Feature / Aspect           | **final**                                                             | **finally**                                       | **finalize()**                                                        |
| -------------------------- | --------------------------------------------------------------------- | ------------------------------------------------- | --------------------------------------------------------------------- |
| **Type**                   | Keyword                                                               | Keyword / Block                                   | Method                                                                |
| **Belongs to**             | Variables, Methods, Classes                                           | Exception Handling                                | Object Class (java.lang.Object)                                       |
| **Purpose**                | To make something constant or unchangeable                            | To execute cleanup code after try-catch           | To perform cleanup before object is destroyed by Garbage Collector    |
| **Usage / Syntax**         | `final int x = 10;` <br>`final void display()` <br>`final class A {}` | `java try { ... } finally { ... } `               | `java protected void finalize() { ... } `                             |
| **Applied To**             | Variable, Method, Class                                               | Used with try-catch block                         | Any class (overridden method)                                         |
| **When Executed**          | During compilation and runtime (constant enforcement)                 | Always after try/catch execution                  | Just before object is garbage collected                               |
| **Who Calls It**           | You (programmer)                                                      | JVM (after try-catch)                             | JVM’s Garbage Collector                                               |
| **Guarantee of Execution** | N/A                                                                   | Almost always (except if JVM shuts down abruptly) | Not guaranteed (depends on GC)                                        |
| **Effect**                 | Prevents modification / inheritance / overriding                      | Ensures cleanup (close file, DB, etc.)            | Used for resource release (deprecated since Java 9)                   |
| **Example**                | `java final int a = 10;`                                              | `java finally { System.out.println("done"); }`    | `java protected void finalize() { System.out.println("GC called"); }` |

 */



public class Final_finally_finalize {
    
}
