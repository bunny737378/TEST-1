package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nh8 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ MainActivity t;

    public /* synthetic */ nh8(MainActivity mainActivity, byte b) {
        this.q = b;
        this.t = mainActivity;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = true;
        MainActivity mainActivity = this.t;
        switch (b) {
            case 0:
                int i = MainActivity.M0;
                mainActivity.w();
                return woi.a;
            case 1:
                int i2 = MainActivity.M0;
                if (!((Boolean) mainActivity.I0.getValue()).booleanValue() && !((Boolean) mainActivity.F0.getValue()).booleanValue()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                int i3 = MainActivity.M0;
                Boolean bool = (Boolean) mainActivity.I0.getValue();
                bool.booleanValue();
                return bool;
            case 3:
                return Boolean.valueOf(mainActivity.L0.b);
            case 4:
                mainActivity.E0.setValue(null);
                i53.A(qt.B(mainActivity), null, null, new wh8(mainActivity, null, (byte) 1), 3);
                return woi.a;
            default:
                int i4 = MainActivity.M0;
                mainActivity.s().b(new ap(bp.u));
                i53.A(qt.B(mainActivity), null, null, new wh8(mainActivity, null, (byte) 3), 3);
                return woi.a;
        }
    }
}
