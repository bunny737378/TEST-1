package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s38 {
    public static final r38 a;
    public static final r38 b;

    static {
        ufc ufcVar = ufc.c;
        r38 r38Var = null;
        try {
            r38Var = (r38) Class.forName("androidx.glance.appwidget.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = r38Var;
        b = new r38();
    }
}
