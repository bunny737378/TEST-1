package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class w7h {
    public static final mu5 a = new mu5("NO_THREAD_ELEMENTS", (byte) 2);
    public static final g8e b = new g8e((byte) 8);
    public static final g8e c = new g8e((byte) 9);
    public static final g8e d = new g8e((byte) 10);

    public static final void a(yb3 yb3Var, Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof e8h)) {
            Object objB = yb3Var.B(c, null);
            objB.getClass();
            ((z7h) objB).a(obj);
            return;
        }
        e8h e8hVar = (e8h) obj;
        z7h[] z7hVarArr = e8hVar.c;
        int length = z7hVarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            z7h z7hVar = z7hVarArr[length];
            z7hVar.getClass();
            z7hVar.a(e8hVar.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public static final Object b(yb3 yb3Var) {
        Object objB = yb3Var.B(b, 0);
        objB.getClass();
        return objB;
    }

    public static final Object c(yb3 yb3Var, Object obj) {
        if (obj == null) {
            obj = b(yb3Var);
        }
        if (obj == 0) {
            return a;
        }
        if (!(obj instanceof Integer)) {
            return ((z7h) obj).b();
        }
        return yb3Var.B(d, new e8h(((Number) obj).intValue(), yb3Var));
    }
}
