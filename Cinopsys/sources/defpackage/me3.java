package defpackage;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class me3 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ ne3 b;

    public me3(ne3 ne3Var, long j) {
        this.b = ne3Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.a);
        this.b.k.k(bundle);
        return null;
    }
}
