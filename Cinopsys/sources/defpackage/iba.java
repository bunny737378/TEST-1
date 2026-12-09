package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class iba {
    public static final hba a;
    public static final hba b;

    static {
        ufc ufcVar = ufc.c;
        hba hbaVar = null;
        try {
            hbaVar = (hba) Class.forName("androidx.glance.appwidget.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = hbaVar;
        b = new hba();
    }
}
