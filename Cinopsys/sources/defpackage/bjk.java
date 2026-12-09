package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes2.dex */
public final class bjk extends k3 {
    public static final Parcelable.Creator<bjk> CREATOR = new wik((byte) 1);
    public final int q;
    public final Account t;
    public final int u;
    public final GoogleSignInAccount v;

    public bjk(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.q = i;
        this.t = account;
        this.u = i2;
        this.v = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.j0(parcel, 2, this.t, i);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u);
        bn1.j0(parcel, 4, this.v, i);
        bn1.s0(parcel, iR0);
    }
}
