package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class j9a extends ad1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9a(paa paaVar, byte b) {
        super(paaVar);
        this.b = b;
        paaVar.getClass();
        switch (b) {
            case 1:
                super(paaVar);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.t53
    public final boolean c(bdk bdkVar) {
        byte b = this.b;
        bdkVar.getClass();
        switch (b) {
            case 0:
                return bdkVar.j.a == taa.t;
            default:
                return bdkVar.j.a == taa.u;
        }
    }

    @Override // defpackage.ad1
    public final int d() {
        byte b = this.b;
        return 7;
    }

    @Override // defpackage.ad1
    public final boolean e(Object obj) {
        switch (this.b) {
            case 0:
                naa naaVar = (naa) obj;
                naaVar.getClass();
                if (naaVar.e || !naaVar.a) {
                    return true;
                }
                return Build.VERSION.SDK_INT >= 26 && !naaVar.b;
            default:
                naa naaVar2 = (naa) obj;
                naaVar2.getClass();
                return !naaVar2.a || naaVar2.c || naaVar2.e;
        }
    }
}
