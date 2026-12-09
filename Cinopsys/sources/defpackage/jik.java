package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class jik extends vhk implements f36, g36 {
    public static final rhk n = lik.a;
    public final Context g;
    public final cjk h;
    public final rhk i;
    public final Set j;
    public final bm2 k;
    public z1f l;
    public m2b m;

    public jik(Context context, cjk cjkVar, bm2 bm2Var) {
        super((byte) 0);
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.g = context;
        this.h = cjkVar;
        this.k = bm2Var;
        this.j = (Set) bm2Var.t;
        this.i = n;
    }

    public final void M(m2b m2bVar) {
        z1f z1fVar = this.l;
        if (z1fVar != null) {
            z1fVar.p();
        }
        Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
        bm2 bm2Var = this.k;
        bm2Var.x = numValueOf;
        cjk cjkVar = this.h;
        this.l = (z1f) this.i.v(this.g, cjkVar.getLooper(), bm2Var, a2f.q, this, this);
        this.m = m2bVar;
        Set set = this.j;
        if (set == null || set.isEmpty()) {
            cjkVar.post(new m70((Object) this, (byte) 11));
            return;
        }
        z1f z1fVar2 = this.l;
        z1fVar2.getClass();
        z1fVar2.f(new vgl(z1fVar2));
    }

    public final void N() {
        z1f z1fVar = this.l;
        if (z1fVar != null) {
            z1fVar.p();
        }
    }

    @Override // defpackage.g36
    public final void a(x43 x43Var) {
        this.m.b(x43Var);
    }

    @Override // defpackage.f36
    public final void f(int i) {
        m2b m2bVar = this.m;
        xhk xhkVar = (xhk) ((h36) m2bVar.x).B.get((i60) m2bVar.u);
        if (xhkVar != null) {
            if (xhkVar.n) {
                xhkVar.q(new x43(17, null, null));
            } else {
                xhkVar.f(i);
            }
        }
    }

    @Override // defpackage.f36
    public final void g() {
        z1f z1fVar = this.l;
        z1fVar.getClass();
        boolean z = false;
        try {
            z1fVar.S.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount googleSignInAccountB = "<<default account>>".equals(account.name) ? eag.a(z1fVar.u).b() : null;
            Integer num = z1fVar.U;
            ual.p(num);
            bjk bjkVar = new bjk(2, account, num.intValue(), googleSignInAccountB);
            oik oikVar = (oik) z1fVar.u();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(oikVar.h);
            int i = cik.a;
            parcelObtain.writeInt(1);
            int iR0 = bn1.r0(parcelObtain, 20293);
            bn1.q0(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            bn1.j0(parcelObtain, 2, bjkVar, 0);
            bn1.s0(parcelObtain, iR0);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                oikVar.g.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.h.post(new zwk(this, new vik(1, new x43(8, null, null), null), z, (byte) 10));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
