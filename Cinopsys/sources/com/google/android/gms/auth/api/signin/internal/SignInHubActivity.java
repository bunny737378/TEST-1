package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import defpackage.bv3;
import defpackage.ds;
import defpackage.eag;
import defpackage.j2g;
import defpackage.k2g;
import defpackage.k88;
import defpackage.kjk;
import defpackage.lbb;
import defpackage.lq5;
import defpackage.m88;
import defpackage.ns7;
import defpackage.oj8;
import defpackage.vjk;
import defpackage.vmb;
import defpackage.x4;
import defpackage.zhk;
import java.lang.reflect.Modifier;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class SignInHubActivity extends lq5 {
    public static boolean X = false;
    public boolean S = false;
    public SignInConfiguration T;
    public boolean U;
    public int V;
    public Intent W;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // defpackage.lq5, defpackage.pw2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Object parcelableExtra;
        GoogleSignInAccount googleSignInAccount;
        if (this.S) {
            return;
        }
        setResult(0);
        if (i != 40962) {
            return;
        }
        if (intent != null) {
            if (Build.VERSION.SDK_INT >= 34) {
                parcelableExtra = x4.c(intent);
            } else {
                parcelableExtra = intent.getParcelableExtra("signInAccount");
                if (!SignInAccount.class.isInstance(parcelableExtra)) {
                    parcelableExtra = null;
                }
            }
            SignInAccount signInAccount = (SignInAccount) parcelableExtra;
            if (signInAccount != null && (googleSignInAccount = signInAccount.t) != null) {
                vjk vjkVarD = vjk.D(this);
                GoogleSignInOptions googleSignInOptions = this.T.t;
                synchronized (vjkVarD) {
                    ((eag) vjkVarD.q).c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.U = true;
                this.V = i2;
                this.W = intent;
                p();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                q(intExtra);
                return;
            }
        }
        q(8);
    }

    @Override // defpackage.lq5, defpackage.pw2, defpackage.ow2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            q(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            q(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bv3.y(bundleExtra, "config", SignInConfiguration.class);
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.T = signInConfiguration;
        if (bundle != null) {
            boolean z = bundle.getBoolean("signingInGoogleApiClients");
            this.U = z;
            if (z) {
                this.V = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bv3.y(bundle, "signInResultData", Intent.class);
                if (intent2 != null) {
                    this.W = intent2;
                    p();
                    return;
                } else {
                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                    setResult(0);
                    finish();
                    return;
                }
            }
            return;
        }
        if (X) {
            setResult(0);
            q(12502);
            return;
        }
        X = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.T);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.S = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            q(17);
        }
    }

    @Override // defpackage.lq5, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        X = false;
    }

    @Override // defpackage.pw2, defpackage.ow2, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.U);
        if (this.U) {
            bundle.putInt("signInResultCode", this.V);
            bundle.putParcelable("signInResultData", this.W);
        }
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
    public final void p() {
        oj8 oj8VarM0 = oj8.m0(this);
        vmb vmbVar = new vmb((Object) this, (byte) 16);
        ns7 ns7Var = (ns7) oj8VarM0.t;
        m88 m88Var = (m88) oj8VarM0.u;
        boolean z = m88Var.c;
        j2g j2gVar = m88Var.b;
        if (z) {
            ds.r("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            ds.r("initLoader must be called on the main thread");
            return;
        }
        j2gVar.getClass();
        k88 k88Var = (k88) k2g.x(j2gVar, 0);
        if (k88Var == null) {
            try {
                m88Var.c = true;
                Set set = zhk.b;
                synchronized (set) {
                }
                kjk kjkVar = new kjk(this, set);
                if (kjk.class.isMemberClass() && !Modifier.isStatic(kjk.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + kjkVar);
                }
                k88 k88Var2 = new k88(kjkVar);
                j2gVar.c(0, k88Var2);
                m88Var.c = false;
                lbb lbbVar = new lbb(k88Var2.l, vmbVar);
                k88Var2.d(ns7Var, lbbVar);
                lbb lbbVar2 = k88Var2.n;
                if (lbbVar2 != null) {
                    k88Var2.h(lbbVar2);
                }
                k88Var2.m = ns7Var;
                k88Var2.n = lbbVar;
            } catch (Throwable th) {
                m88Var.c = false;
                throw th;
            }
        } else {
            lbb lbbVar3 = new lbb(k88Var.l, vmbVar);
            k88Var.d(ns7Var, lbbVar3);
            lbb lbbVar4 = k88Var.n;
            if (lbbVar4 != null) {
                k88Var.h(lbbVar4);
            }
            k88Var.m = ns7Var;
            k88Var.n = lbbVar3;
        }
        X = false;
    }

    public final void q(int i) {
        Status status = new Status(i, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        X = false;
    }
}
