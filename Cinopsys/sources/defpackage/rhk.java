package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class rhk extends ick {
    public final /* synthetic */ byte r;

    @Override // defpackage.ick
    public final f50 v(Context context, Looper looper, bm2 bm2Var, Object obj, f36 f36Var, g36 g36Var) {
        switch (this.r) {
            case 0:
                bm2Var.getClass();
                Integer num = (Integer) bm2Var.x;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new z1f(context, looper, bm2Var, bundle, f36Var, g36Var);
            case 1:
                throw lra.k(obj);
            case 2:
                return new njk(context, looper, bm2Var, (ojk) obj, (xhk) f36Var, (xhk) g36Var);
            case 3:
                return new mjk(context, looper, bm2Var, (GoogleSignInOptions) obj, (xhk) f36Var, (xhk) g36Var);
            default:
                return super.v(context, looper, bm2Var, obj, f36Var, g36Var);
        }
    }

    @Override // defpackage.ick
    public final /* synthetic */ f50 w(Context context, Looper looper, bm2 bm2Var, Object obj, xhk xhkVar, xhk xhkVar2) {
        switch (this.r) {
            case 4:
                return new rjk(context, looper, bm2Var, xhkVar, xhkVar2);
            default:
                return super.w(context, looper, bm2Var, obj, xhkVar, xhkVar2);
        }
    }
}
