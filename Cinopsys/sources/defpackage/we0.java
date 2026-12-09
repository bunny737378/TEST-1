package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class we0 {
    public static final int a;

    static {
        Object acdVar;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            acdVar = property != null ? edg.G0(10, property) : null;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Integer num = (Integer) (acdVar instanceof acd ? null : acdVar);
        a = num != null ? num.intValue() : 2097152;
    }
}
