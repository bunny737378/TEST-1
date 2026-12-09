package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mj8 {
    public static final lj8 a;
    public static final lj8 b;

    static {
        ufc ufcVar = ufc.c;
        lj8 lj8Var = null;
        try {
            lj8Var = (lj8) Class.forName("androidx.glance.appwidget.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lj8Var;
        b = new lj8();
    }
}
