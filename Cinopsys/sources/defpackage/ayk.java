package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ayk extends BroadcastReceiver {
    public ih1 a;
    public boolean b = false;
    public final y9e c;

    public ayk(y9e y9eVar) {
        this.c = y9eVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            nuk.h("ProxyBillingReceiver", "Null intent!");
            return;
        }
        nuk.g("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        boolean zEquals = Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
        y9e y9eVar = this.c;
        if (zEquals) {
            if (!intent.hasExtra("RESPONSE_CODE")) {
                nuk.h("ProxyBillingReceiver", "Missing RESPONSE_CODE in intent.");
                if (y9eVar != null) {
                    y9eVar.L(null, intent.getLongExtra("billingClientTransactionId", 0L));
                    return;
                }
                return;
            }
            hh1 hh1VarA = ih1.a();
            hh1VarA.q = intent.getIntExtra("RESPONSE_CODE", 0);
            String stringExtra = intent.getStringExtra("DEBUG_MESSAGE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            hh1VarA.u = stringExtra;
            ih1 ih1VarA = hh1VarA.a();
            this.a = ih1VarA;
            if (y9eVar != null) {
                y9eVar.L(ih1VarA, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
            nuk.h("ProxyBillingReceiver", "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction())));
            return;
        }
        this.b = true;
        if (y9eVar != null) {
            long longExtra = intent.getLongExtra("billingClientTransactionId", 0L);
            try {
                b7l b7lVarQ = f7l.q();
                b7lVarQ.h(4);
                b7lVarQ.d(w6l.y);
                f7l f7lVar = (f7l) b7lVarQ.a();
                a8l a8lVarS = d8l.s();
                l7l l7lVar = (l7l) y9eVar.t;
                if (longExtra != 0) {
                    h7l h7lVar = (h7l) l7lVar.l();
                    h7lVar.f(longExtra);
                    l7lVar = (l7l) h7lVar.a();
                }
                a8lVarS.d(l7lVar);
                a8lVarS.b();
                d8l.w((d8l) a8lVarS.t, f7lVar);
                ((b13) y9eVar.u).o((d8l) a8lVarS.a());
            } catch (Throwable th) {
                nuk.i("BillingLogger", "Unable to log.", th);
            }
        }
    }
}
