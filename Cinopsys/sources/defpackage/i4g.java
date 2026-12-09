package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class i4g {
    public static final /* synthetic */ int a = 0;

    static {
        Object acdVar;
        Object acdVar2;
        rpe.H();
        try {
            acdVar = bd1.class.getCanonicalName();
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (dcd.a(acdVar) != null) {
            acdVar = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            acdVar2 = i4g.class.getCanonicalName();
        } catch (Throwable th2) {
            acdVar2 = new acd(th2);
        }
        if (dcd.a(acdVar2) != null) {
            acdVar2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
