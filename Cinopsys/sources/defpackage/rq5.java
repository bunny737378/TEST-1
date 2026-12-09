package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rq5 {
    public static final rrf b = new rrf(0);
    public final /* synthetic */ wq5 a;

    public rq5(wq5 wq5Var) {
        this.a = wq5Var;
    }

    public static Class a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        rrf rrfVar = b;
        rrf rrfVar2 = (rrf) rrfVar.get(classLoader);
        if (rrfVar2 == null) {
            rrfVar2 = new rrf(0);
            rrfVar.put(classLoader, rrfVar2);
        }
        Class cls = (Class) rrfVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        rrfVar2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassCastException e) {
            throw new at3(lra.p("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e, (byte) 2);
        } catch (ClassNotFoundException e2) {
            throw new at3(lra.p("Unable to instantiate fragment ", str, ": make sure class name exists"), e2, (byte) 2);
        }
    }
}
