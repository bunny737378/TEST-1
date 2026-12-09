package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class lxk extends qtk implements bwk {
    public final /* synthetic */ zwk f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lxk(bxk bxkVar, zwk zwkVar) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f = zwkVar;
    }

    @Override // defpackage.qtk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        b();
        return true;
    }

    @Override // defpackage.bwk
    public final void b() {
        this.f.run();
    }
}
