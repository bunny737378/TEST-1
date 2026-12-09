package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class gjk extends b36 {
    public static final pe8 l = new pe8("Auth.Api.Identity.Authorization.API", new rhk((byte) 4), new pp6(24));
    public final String k;

    public gjk(Context context, ejk ejkVar) {
        super(context, l, ejkVar, a36.c);
        byte[] bArr = new byte[16];
        hjk.a.nextBytes(bArr);
        this.k = Base64.encodeToString(bArr, 11);
    }

    public static dm0 d(Intent intent) throws h60 {
        Status status = Status.y;
        if (intent == null) {
            throw new h60(status);
        }
        Status status2 = (Status) dbb.x(intent, "status", Status.CREATOR);
        if (status2 == null) {
            throw new h60(Status.A);
        }
        if (!status2.d()) {
            throw new h60(status2);
        }
        dm0 dm0Var = (dm0) dbb.x(intent, "authorization_result", dm0.CREATOR);
        if (dm0Var != null) {
            return dm0Var;
        }
        throw new h60(status);
    }

    public final nfl c(AuthorizationRequest authorizationRequest) {
        int i;
        cm0 cm0VarD = AuthorizationRequest.d();
        cm0VarD.c(authorizationRequest.q);
        Bundle bundle = authorizationRequest.A;
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                int[] iArrF = lra.F(11);
                int length = iArrF.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i = 0;
                        break;
                    }
                    i = iArrF[i2];
                    if (b3.a(i).equals(str)) {
                        break;
                    }
                    i2++;
                }
                if (string != null && i != 0) {
                    Bundle bundle2 = cm0VarD.i;
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        cm0VarD.i = bundle2;
                    }
                    bundle2.putString(b3.a(i), string);
                }
            }
        }
        boolean z = authorizationRequest.z;
        String str2 = authorizationRequest.y;
        String str3 = authorizationRequest.x;
        Account account = authorizationRequest.w;
        String str4 = authorizationRequest.t;
        if (str2 != null) {
            cm0VarD.g = str2;
        }
        if (str3 != null) {
            ual.m(str3);
            cm0VarD.f = str3;
        }
        if (account != null) {
            cm0VarD.e = account;
        }
        if (authorizationRequest.v && str4 != null) {
            String str5 = cm0VarD.b;
            ual.j("two different server client ids provided", str5 == null || str5.equals(str4));
            cm0VarD.b = str4;
            cm0VarD.d = true;
        }
        if (authorizationRequest.u && str4 != null) {
            String str6 = cm0VarD.b;
            ual.j("two different server client ids provided", str6 == null || str6.equals(str4));
            cm0VarD.b = str4;
            cm0VarD.c = true;
            cm0VarD.h = z;
            if (z) {
                cm0VarD.k |= 1;
            }
        }
        cm0VarD.j = authorizationRequest.B;
        cm0VarD.k = authorizationRequest.C;
        cm0VarD.g = this.k;
        AuthorizationRequest authorizationRequestA = cm0VarD.a();
        iyg iygVarB = iyg.b();
        iygVarB.a = new a85[]{o7g.g};
        iygVarB.d = new fjk(this, authorizationRequestA);
        iygVarB.b = false;
        iygVarB.c = (short) 1534;
        return b(0, iygVarB.a());
    }
}
