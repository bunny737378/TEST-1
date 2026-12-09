package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s42 {
    public static final tka a;

    static {
        String property = System.getProperty("ktor.internal.cio.disable.chararray.pooling");
        a = property != null ? Boolean.parseBoolean(property) : false ? new q42() : new r42(4096);
    }
}
