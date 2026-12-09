package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public class t64 extends iq5 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public final q64 k0;
    public final r64 l0;
    public int m0;
    public int n0;
    public boolean o0;
    public boolean p0;
    public int q0;
    public boolean r0;
    public final ztk s0;
    public Dialog t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;

    public t64() {
        new m70((Object) this, (byte) 3);
        this.k0 = new q64(this);
        this.l0 = new r64(this);
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = true;
        this.p0 = true;
        this.q0 = -1;
        this.s0 = new ztk((Object) this, (byte) 17);
        this.x0 = false;
    }

    @Override // defpackage.iq5
    public final void E(Context context) {
        super.E(context);
        d3a d3aVar = this.e0;
        d3aVar.getClass();
        d3a.a("observeForever");
        ztk ztkVar = this.s0;
        a88 a88Var = new a88(d3aVar, ztkVar);
        c88 c88Var = (c88) d3aVar.b.b(ztkVar, a88Var);
        if (c88Var instanceof b88) {
            ds.i("Cannot add the same observer with different lifecycles");
            return;
        }
        if (c88Var == null) {
            a88Var.a(true);
        }
        if (this.w0) {
            return;
        }
        this.v0 = false;
    }

    @Override // defpackage.iq5
    public final void F(Bundle bundle) {
        Parcelable parcelable;
        this.U = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.L.P(parcelable);
            wq5 wq5Var = this.L;
            wq5Var.E = false;
            wq5Var.F = false;
            wq5Var.L.g = false;
            wq5Var.t(1);
        }
        wq5 wq5Var2 = this.L;
        if (wq5Var2.s < 1) {
            wq5Var2.E = false;
            wq5Var2.F = false;
            wq5Var2.L.g = false;
            wq5Var2.t(1);
        }
        new Handler();
        this.p0 = this.O == 0;
        if (bundle != null) {
            this.m0 = bundle.getInt("android:style", 0);
            this.n0 = bundle.getInt("android:theme", 0);
            this.o0 = bundle.getBoolean("android:cancelable", true);
            this.p0 = bundle.getBoolean("android:showsDialog", this.p0);
            this.q0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // defpackage.iq5
    public final void G() {
        this.U = true;
        Dialog dialog = this.t0;
        if (dialog != null) {
            this.u0 = true;
            dialog.setOnDismissListener(null);
            this.t0.dismiss();
            if (!this.v0) {
                onDismiss(this.t0);
            }
            this.t0 = null;
            this.x0 = false;
        }
    }

    @Override // defpackage.iq5
    public final void H() {
        this.U = true;
        if (!this.w0 && !this.v0) {
            this.v0 = true;
        }
        this.e0.h(this.s0);
    }

    @Override // defpackage.iq5
    public final LayoutInflater I(Bundle bundle) {
        LayoutInflater layoutInflaterI = super.I(bundle);
        boolean z = this.p0;
        if (z && !this.r0) {
            if (z && !this.x0) {
                try {
                    this.r0 = true;
                    Dialog dialogZ = Z();
                    this.t0 = dialogZ;
                    if (this.p0) {
                        int i = this.m0;
                        if (i == 1 || i == 2) {
                            dialogZ.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogZ.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogZ.requestWindowFeature(1);
                        }
                        kq5 kq5Var = this.K;
                        Context context = kq5Var != null ? kq5Var.v : null;
                        if (context instanceof Activity) {
                            this.t0.setOwnerActivity((Activity) context);
                        }
                        this.t0.setCancelable(this.o0);
                        this.t0.setOnCancelListener(this.k0);
                        this.t0.setOnDismissListener(this.l0);
                        this.x0 = true;
                    } else {
                        this.t0 = null;
                    }
                    this.r0 = false;
                } catch (Throwable th) {
                    this.r0 = false;
                    throw th;
                }
            }
            if (wq5.F(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.t0;
            if (dialog != null) {
                return layoutInflaterI.cloneInContext(dialog.getContext());
            }
        } else if (wq5.F(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.p0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterI;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterI;
    }

    @Override // defpackage.iq5
    public final void K(Bundle bundle) {
        Dialog dialog = this.t0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.m0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.n0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.o0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.p0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.q0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.iq5
    public final void L() {
        this.U = true;
        Dialog dialog = this.t0;
        if (dialog != null) {
            this.u0 = false;
            dialog.show();
            View decorView = this.t0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // defpackage.iq5
    public final void M() {
        this.U = true;
        Dialog dialog = this.t0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.iq5
    public final void Q(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.Q(layoutInflater, viewGroup, bundle);
        if (this.t0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.t0.onRestoreInstanceState(bundle2);
    }

    public Dialog Z() {
        if (wq5.F(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new tw2(W(), this.n0);
    }

    @Override // defpackage.iq5
    public final ayc d() {
        return new s64(this, new s64(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.u0) {
            return;
        }
        if (wq5.F(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.v0) {
            return;
        }
        this.v0 = true;
        this.w0 = false;
        Dialog dialog = this.t0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.t0.dismiss();
        }
        this.u0 = true;
        if (this.q0 >= 0) {
            wq5 wq5VarR = r();
            int i = this.q0;
            if (i < 0) {
                ds.i(bjb.C(i, "Bad id: "));
                return;
            } else {
                wq5VarR.w(new vq5(wq5VarR, i), true);
                this.q0 = -1;
                return;
            }
        }
        iv0 iv0Var = new iv0(r());
        iv0Var.o = true;
        wq5 wq5Var = this.J;
        if (wq5Var == null || wq5Var == iv0Var.p) {
            iv0Var.c(new gr5(3, this));
            iv0Var.e(true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
