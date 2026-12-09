package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ggl extends hgl {
    public static final hgl e;

    static {
        hgl hglVarA = new ggl(null, new rrf(0)).a();
        e = hglVarA;
        ggl gglVar = new ggl(hglVarA, new rrf(0));
        boolean z = !gglVar.c;
        Boolean bool = Boolean.TRUE;
        qgl.B("Can't mutate after handing to trace", z);
        qgl.B("Key already present", !gglVar.b());
        gglVar.b.put(hgl.d, bool);
        gglVar.a();
    }
}
