package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class i5l extends etk implements qfl {
    public static final /* synthetic */ int g = 0;
    public final int f;

    public i5l(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        ual.k(bArr.length == 25);
        this.f = Arrays.hashCode(bArr);
    }

    public static byte[] g(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.etk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            vr6 vr6VarE = e();
            parcel2.writeNoException();
            luk.b(parcel2, vr6VarE);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f);
        return true;
    }

    @Override // defpackage.qfl
    public final int b() {
        return this.f;
    }

    @Override // defpackage.qfl
    public final vr6 e() {
        return new uka(f());
    }

    public final boolean equals(Object obj) {
        vr6 vr6VarE;
        if (obj instanceof qfl) {
            try {
                qfl qflVar = (qfl) obj;
                if (qflVar.b() == this.f && (vr6VarE = qflVar.e()) != null) {
                    return Arrays.equals(f(), (byte[]) uka.g(vr6VarE));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public abstract byte[] f();

    public final int hashCode() {
        return this.f;
    }
}
