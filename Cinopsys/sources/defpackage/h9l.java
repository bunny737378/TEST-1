package defpackage;

import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class h9l extends qtk implements n1l {
    public final /* synthetic */ AtomicReference f;
    public final /* synthetic */ eal g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9l(eal ealVar, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f = atomicReference;
        this.g = ealVar;
    }

    @Override // defpackage.n1l
    public final void B(abl ablVar) {
        AtomicReference atomicReference = this.f;
        synchronized (atomicReference) {
            k2l k2lVar = ((f4l) this.g.q).x;
            f4l.m(k2lVar);
            k2lVar.F.b("[sgtm] Got upload batches from service. count", Integer.valueOf(ablVar.q.size()));
            atomicReference.set(ablVar);
            atomicReference.notifyAll();
        }
    }

    @Override // defpackage.qtk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        abl ablVar = (abl) stk.a(parcel, abl.CREATOR);
        stk.d(parcel);
        B(ablVar);
        return true;
    }
}
