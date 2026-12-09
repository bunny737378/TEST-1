package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class xx6 implements kka, el4 {
    public final /* synthetic */ byte q;
    public int t;

    public xx6(byte b) {
        this.q = b;
        switch (b) {
            case 1:
                this.t = -1;
                break;
            default:
                this.t = 0;
                break;
        }
    }

    @Override // defpackage.el4
    public final int b(Context context, String str, boolean z) {
        return 0;
    }

    @Override // defpackage.el4
    public final int c(Context context, String str) {
        return this.t;
    }

    @Override // defpackage.kka
    public final String f() {
        switch (this.q) {
            case 2:
                return bjb.r(new StringBuilder("expected at least "), this.t, " digits");
            default:
                return bjb.r(new StringBuilder("expected at most "), this.t, " digits");
        }
    }

    public /* synthetic */ xx6(int i, byte b) {
        this.q = b;
        this.t = i;
    }
}
