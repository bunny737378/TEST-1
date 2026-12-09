package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class mjk extends z26 {
    public final GoogleSignInOptions R;

    public mjk(Context context, Looper looper, bm2 bm2Var, GoogleSignInOptions googleSignInOptions, xhk xhkVar, xhk xhkVar2) {
        u46 u46Var;
        super(context, looper, 91, bm2Var, xhkVar, xhkVar2);
        Set<Scope> set = (Set) bm2Var.u;
        if (googleSignInOptions != null) {
            u46Var = new u46();
            u46Var.a = new HashSet();
            u46Var.h = new HashMap();
            u46Var.a = new HashSet(googleSignInOptions.t);
            u46Var.b = googleSignInOptions.w;
            u46Var.c = googleSignInOptions.x;
            u46Var.d = googleSignInOptions.v;
            u46Var.e = googleSignInOptions.y;
            u46Var.f = googleSignInOptions.u;
            u46Var.g = googleSignInOptions.z;
            u46Var.h = GoogleSignInOptions.e(googleSignInOptions.A);
            u46Var.i = googleSignInOptions.B;
        } else {
            u46Var = new u46();
            u46Var.a = new HashSet();
            u46Var.h = new HashMap();
        }
        byte[] bArr = new byte[16];
        hjk.a.nextBytes(bArr);
        u46Var.i = Base64.encodeToString(bArr, 11);
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = u46Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = u46Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (u46Var.d && (u46Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.D);
        }
        this.R = new GoogleSignInOptions(3, new ArrayList(hashSet2), u46Var.f, u46Var.d, u46Var.b, u46Var.c, u46Var.e, u46Var.g, u46Var.h, u46Var.i);
    }

    @Override // defpackage.nd1, defpackage.f50
    public final int i() {
        return 12451000;
    }

    @Override // defpackage.nd1
    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof wjk ? (wjk) iInterfaceQueryLocalInterface : new wjk(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 1);
    }

    @Override // defpackage.nd1
    public final String v() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // defpackage.nd1
    public final String w() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
