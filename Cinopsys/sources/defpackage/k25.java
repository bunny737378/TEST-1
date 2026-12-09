package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k25 {
    public static final j25 a = new j25();
    public static final j25 b;

    static {
        ufc ufcVar = ufc.c;
        j25 j25Var = null;
        try {
            j25Var = (j25) Class.forName("androidx.glance.appwidget.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = j25Var;
    }
}
