package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class lq5 extends pw2 {
    public boolean P;
    public boolean Q;
    public final ehd N = new ehd(new kq5(this));
    public final ss7 O = new ss7(this, true);
    public boolean R = true;

    public lq5() {
        final byte b = 1;
        ((pq6) this.v.u).H("android:support:lifecycle", new iw2(this, (byte) 2));
        final byte b2 = 0;
        this.B.add(new r63(this) { // from class: jq5
            public final /* synthetic */ lq5 b;

            {
                this.b = this;
            }

            @Override // defpackage.r63
            public final void accept(Object obj) {
                byte b3 = b2;
                lq5 lq5Var = this.b;
                switch (b3) {
                    case 0:
                        lq5Var.N.x();
                        break;
                    default:
                        lq5Var.N.x();
                        break;
                }
            }
        });
        this.D.add(new r63(this) { // from class: jq5
            public final /* synthetic */ lq5 b;

            {
                this.b = this;
            }

            @Override // defpackage.r63
            public final void accept(Object obj) {
                byte b3 = b;
                lq5 lq5Var = this.b;
                switch (b3) {
                    case 0:
                        lq5Var.N.x();
                        break;
                    default:
                        lq5Var.N.x();
                        break;
                }
            }
        });
        j(new jw2(this, b));
    }

    public static boolean o(wq5 wq5Var) {
        boolean zO = false;
        for (iq5 iq5Var : wq5Var.c.w()) {
            if (iq5Var != null) {
                if (iq5Var.o() != null) {
                    zO |= o(iq5Var.l());
                }
                if (iq5Var.d0.i.compareTo(ds7.v) >= 0) {
                    iq5Var.d0.g(ds7.u);
                    zO = true;
                }
            }
        }
        return zO;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.P);
        printWriter.print(" mResumed=");
        printWriter.print(this.Q);
        printWriter.print(" mStopped=");
        printWriter.print(this.R);
        if (getApplication() != null) {
            oj8.m0(this).j0(str3, printWriter);
        }
        ((kq5) this.N.q).x.v(str, fileDescriptor, printWriter, strArr);
    }

    public final wq5 n() {
        return ((kq5) this.N.q).x;
    }

    @Override // defpackage.pw2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.x();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.pw2, defpackage.ow2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.d(cs7.ON_CREATE);
        wq5 wq5Var = ((kq5) this.N.q).x;
        wq5Var.E = false;
        wq5Var.F = false;
        wq5Var.L.g = false;
        wq5Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((kq5) this.N.q).x.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((kq5) this.N.q).x.k();
        this.O.d(cs7.ON_DESTROY);
    }

    @Override // defpackage.pw2, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((kq5) this.N.q).x.i();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.Q = false;
        ((kq5) this.N.q).x.t(5);
        this.O.d(cs7.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.O.d(cs7.ON_RESUME);
        wq5 wq5Var = ((kq5) this.N.q).x;
        wq5Var.E = false;
        wq5Var.F = false;
        wq5Var.L.g = false;
        wq5Var.t(7);
    }

    @Override // defpackage.pw2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.x();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        ehd ehdVar = this.N;
        ehdVar.x();
        super.onResume();
        this.Q = true;
        ((kq5) ehdVar.q).x.y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        ehd ehdVar = this.N;
        ehdVar.x();
        kq5 kq5Var = (kq5) ehdVar.q;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            wq5 wq5Var = kq5Var.x;
            wq5Var.E = false;
            wq5Var.F = false;
            wq5Var.L.g = false;
            wq5Var.t(4);
        }
        kq5Var.x.y(true);
        this.O.d(cs7.ON_START);
        wq5 wq5Var2 = kq5Var.x;
        wq5Var2.E = false;
        wq5Var2.F = false;
        wq5Var2.L.g = false;
        wq5Var2.t(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.N.x();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.R = true;
        while (o(n())) {
        }
        wq5 wq5Var = ((kq5) this.N.q).x;
        wq5Var.F = true;
        wq5Var.L.g = true;
        wq5Var.t(4);
        this.O.d(cs7.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((kq5) this.N.q).x.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }
}
