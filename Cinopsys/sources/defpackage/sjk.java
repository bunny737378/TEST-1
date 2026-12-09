package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes2.dex */
public final class sjk extends BasePendingResult {
    public final /* synthetic */ byte k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjk(zhk zhkVar, byte b) {
        super(zhkVar);
        this.k = b;
        pe8 pe8Var = f81.e;
        ual.q("GoogleApiClient must not be null", zhkVar);
        ual.q("Api must not be null", pe8Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ecd b(Status status) {
        byte b = this.k;
        return status;
    }

    public final void g(f50 f50Var) {
        switch (this.k) {
            case 0:
                mjk mjkVar = (mjk) f50Var;
                wjk wjkVar = (wjk) mjkVar.u();
                qjk qjkVar = new qjk(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = mjkVar.R;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(wjkVar.h);
                int i = ljk.a;
                parcelObtain.writeStrongBinder(qjkVar);
                ljk.b(parcelObtain, googleSignInOptions);
                wjkVar.a(parcelObtain, 102);
                break;
            default:
                mjk mjkVar2 = (mjk) f50Var;
                wjk wjkVar2 = (wjk) mjkVar2.u();
                qjk qjkVar2 = new qjk(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = mjkVar2.R;
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(wjkVar2.h);
                int i2 = ljk.a;
                parcelObtain2.writeStrongBinder(qjkVar2);
                ljk.b(parcelObtain2, googleSignInOptions2);
                wjkVar2.a(parcelObtain2, 103);
                break;
        }
    }

    public final void h(Status status) {
        ual.j("Failed result must not be success", !status.d());
        e(b(status));
    }
}
