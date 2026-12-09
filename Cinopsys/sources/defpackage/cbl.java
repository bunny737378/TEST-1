package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cbl implements ThreadFactory {
    public static final /* synthetic */ cbl a = new cbl();

    @Override // java.util.concurrent.ThreadFactory
    public final /* synthetic */ Thread newThread(Runnable runnable) {
        Object obj = zal.i;
        return new Thread(runnable, "ProcessStablePhenotypeFlag");
    }
}
