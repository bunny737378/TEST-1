package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s0 {
    public abstract zu1 a();

    public sa3 b() {
        return ha8.c;
    }

    public final Object c(CharSequence charSequence) {
        String str;
        charSequence.getClass();
        try {
            v4b v4bVar = a().c;
            v4bVar.getClass();
            try {
                return d(yg7.K(v4bVar, charSequence, b()));
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (message == null) {
                    str = "The value parsed from '" + ((Object) charSequence) + "' is invalid";
                } else {
                    str = message + " (when parsing '" + ((Object) charSequence) + "')";
                }
                throw new pt3(str, e);
            }
        } catch (n4b e2) {
            throw new pt3("Failed to parse value from '" + ((Object) charSequence) + '\'', e2);
        }
    }

    public Object d(sa3 sa3Var) {
        ry6 ry6Var = (ry6) sa3Var;
        ry6Var.getClass();
        return ry6Var.c();
    }
}
