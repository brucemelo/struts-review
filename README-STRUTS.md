# How Struts works (request lifecycle)

This summary shows the flow of a request in Struts, from the request to the response.

## 1) Entry through the filter
- The container (Jakarta Servlet) forwards the request to `StrutsPrepareAndExecuteFilter`.
- Struts parses the URL, finds the action, and prepares the execution context.

## 2) ActionInvocation creation
- Struts creates an `ActionInvocation`, which encapsulates the action, the context, and the interceptor stack.
- The default stack includes interceptors such as `params`, which populate request data.

## 3) Interceptors (before the action)
- Each interceptor runs logic before the action (for example validation, conversion, parameter population).
- The `params` interceptor uses ValueStack/OGNL to set values on the action properties.

## 4) Action execution
- The action runs (usually the `execute` method) and returns a logical result such as `success`.

## 5) Interceptors (after the action)
- After the action returns, interceptors can run post-processing logic.

## 6) Result resolution
- Struts maps the result to a view (JSP, FreeMarker, etc.).
- The view accesses data through the ValueStack.

## 7) Response
- The container sends the response back to the client with the rendered HTML.

## Key concepts
- **ActionContext/ValueStack:** stores request data and allows views to read properties.
- **OGNL:** used to navigate and set properties in the stack during parameter binding.
- **Interceptors:** implement cross-cutting logic (validation, security, conversion, logging).

## Where this appears in the project
- `struts.xml`: maps `students` and `courses` to their actions.
- `StudentAction` and `CourseAction`: return `success` and expose lists on the ValueStack.
- `students.jsp` and `courses.jsp`: consume data via Struts tags.
