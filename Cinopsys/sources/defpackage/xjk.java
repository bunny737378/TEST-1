package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class xjk extends vhk {
    public final /* synthetic */ byte g = 0;
    public final Object h;

    public xjk(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 1);
        this.h = revocationBoundService;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.vhk
    public final boolean L(int i, Parcel parcel, Parcel parcel2) throws JSONException {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        String strD;
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    M();
                    eag eagVarA = eag.a(revocationBoundService);
                    GoogleSignInAccount googleSignInAccountB = eagVarA.b();
                    GoogleSignInOptions googleSignInOptionsD = GoogleSignInOptions.C;
                    if (googleSignInAccountB != null) {
                        String strD2 = eagVarA.d("defaultGoogleSignInAccount");
                        if (TextUtils.isEmpty(strD2) || (strD = eagVarA.d(eag.f("googleSignInOptions", strD2))) == null) {
                            googleSignInOptionsD = null;
                        } else {
                            try {
                                googleSignInOptionsD = GoogleSignInOptions.d(strD);
                            } catch (JSONException unused) {
                                googleSignInOptionsD = null;
                            }
                        }
                    }
                    ual.p(googleSignInOptionsD);
                    jjk jjkVar = new jjk(revocationBoundService, f81.e, googleSignInOptionsD, new a36(new xe8((byte) 24), Looper.getMainLooper()));
                    Context context = jjkVar.a;
                    zhk zhkVar = jjkVar.h;
                    if (googleSignInAccountB != null) {
                        boolean z = jjkVar.c() == 3;
                        zp6 zp6Var = ujk.a;
                        if (zp6Var.c <= 3) {
                            Log.d(zp6Var.a, zp6Var.b.concat("Revoking access"));
                        }
                        String strD3 = eag.a(context).d("refreshToken");
                        ujk.a(context);
                        if (!z) {
                            sjk sjkVar = new sjk(zhkVar, (byte) 1);
                            zhkVar.a(sjkVar);
                            basePendingResult2 = sjkVar;
                        } else if (strD3 == null) {
                            zp6 zp6Var2 = ijk.u;
                            Status status = new Status(4, null, null, null);
                            ual.j("Status code must not be SUCCESS", !status.d());
                            sik sikVar = new sik(status);
                            sikVar.e(status);
                            basePendingResult2 = sikVar;
                        } else {
                            ijk ijkVar = new ijk(strD3);
                            new Thread(ijkVar).start();
                            basePendingResult2 = ijkVar.t;
                        }
                        basePendingResult2.a(new thk(basePendingResult2, new jyg(), new j7k()));
                    } else {
                        boolean z2 = jjkVar.c() == 3;
                        zp6 zp6Var3 = ujk.a;
                        if (zp6Var3.c <= 3) {
                            Log.d(zp6Var3.a, zp6Var3.b.concat("Signing out"));
                        }
                        ujk.a(context);
                        if (z2) {
                            w9g w9gVar = new w9g(zhkVar);
                            w9gVar.e(Status.w);
                            basePendingResult = w9gVar;
                        } else {
                            sjk sjkVar2 = new sjk(zhkVar, (byte) 0);
                            zhkVar.a(sjkVar2);
                            basePendingResult = sjkVar2;
                        }
                        basePendingResult.a(new thk(basePendingResult, new jyg(), new j7k()));
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    M();
                    vjk.D(revocationBoundService).E();
                }
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                Status status2 = (Status) ljk.a(parcel, Status.CREATOR);
                dm0 dm0Var = (dm0) ljk.a(parcel, dm0.CREATOR);
                ljk.c(parcel);
                boolean zD = status2.d();
                nfl nflVar = ((jyg) obj).a;
                if (zD) {
                    nflVar.l(dm0Var);
                } else {
                    nflVar.n(e9e.n(status2));
                }
                return true;
        }
    }

    public final void M() {
        if (sqh.x((RevocationBoundService) this.h, Binder.getCallingUid())) {
            return;
        }
        int callingUid = Binder.getCallingUid();
        StringBuilder sb = new StringBuilder(String.valueOf(callingUid).length() + 41);
        sb.append("Calling UID ");
        sb.append(callingUid);
        sb.append(" is not Google Play services.");
        throw new SecurityException(sb.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjk(gjk gjkVar, jyg jygVar) {
        super("com.google.android.gms.auth.api.identity.internal.IAuthorizationCallback", (byte) 1);
        this.h = jygVar;
    }
}
