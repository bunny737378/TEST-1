package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zfl extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ ngl c;

    public zfl(ngl nglVar, boolean z) {
        this.c = nglVar;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        if (!this.a) {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter) {
        zfl zflVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    zflVar = this;
                    context.registerReceiver(zflVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    zflVar = this;
                    context.registerReceiver(zflVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                zflVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void c(Context context) {
        if (!this.a) {
            nuk.h("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.a = false;
        }
    }

    public final void d(Bundle bundle, ih1 ih1Var, int i, w6l w6lVar, long j, boolean z) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            ngl nglVar = this.c;
            if (byteArray != null) {
                nglVar.c.I(y5l.u(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, z);
            } else {
                nglVar.c.I(wwk.b(23, i, ih1Var, null, w6lVar), j, z);
            }
        } catch (Throwable unused) {
            nuk.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        w6l w6lVar;
        ih1 ih1VarE;
        long j;
        ih1 ih1Var;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        w6l w6lVar2 = w6l.v;
        w6l w6lVar3 = w6l.u;
        w6l w6lVar4 = w6l.w;
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    w6lVar = w6lVar4;
                } else {
                    w6lVar = w6l.t;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                w6lVar = w6lVar2;
            } else {
                w6lVar = w6l.t;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            w6lVar = w6lVar3;
        } else {
            w6lVar = w6l.t;
        }
        int i = (w6lVar.equals(w6lVar2) || w6lVar.equals(w6lVar4)) ? 2 : w6lVar.equals(w6lVar3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        ngl nglVar = this.c;
        if (extras == null) {
            nuk.h("BillingBroadcastManager", "Bundle is null.");
            y9e y9eVar = nglVar.c;
            ih1 ih1Var2 = dxk.h;
            y9eVar.D(wwk.b(11, i, ih1Var2, null, w6lVar));
            ki1 ki1Var = nglVar.b;
            if (ki1Var != null) {
                ki1Var.y(ih1Var2, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = nuk.a;
            hh1 hh1VarA = ih1.a();
            hh1VarA.q = nuk.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                nuk.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    nuk.g("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else {
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    } else {
                        nuk.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                    }
                    hh1VarA.t = iIntValue;
                    hh1VarA.u = nuk.f("BillingBroadcastManager", intent.getExtras());
                    ih1VarE = hh1VarA.a();
                }
            }
            iIntValue = 0;
            hh1VarA.t = iIntValue;
            hh1VarA.u = nuk.f("BillingBroadcastManager", intent.getExtras());
            ih1VarE = hh1VarA.a();
        } else {
            ih1VarE = nuk.e(intent, "BillingBroadcastManager");
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!w6lVar.equals(w6lVar3) && !w6lVar.equals(w6lVar2)) {
            if (w6lVar.equals(w6lVar4)) {
                if (ih1VarE.a != 0) {
                    d(extras, ih1VarE, i, w6lVar, j2, z);
                    nglVar.b.y(ih1VarE, quk.p());
                    return;
                }
                nglVar.getClass();
                nuk.h("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                y9e y9eVar2 = nglVar.c;
                ih1 ih1Var3 = dxk.h;
                y9eVar2.I(wwk.b(141, i, ih1Var3, null, w6lVar), j2, z);
                nglVar.b.y(ih1Var3, quk.p());
                return;
            }
            return;
        }
        wuk wukVar = nglVar.g;
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            yhc yhcVarJ = nuk.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"), wukVar);
            if (yhcVarJ == null) {
                nuk.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
            } else {
                arrayList.add(yhcVarJ);
            }
        } else {
            j = 0;
            nuk.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                yhc yhcVarJ2 = nuk.j(stringArrayList.get(i3), stringArrayList2.get(i3), wukVar);
                if (yhcVarJ2 != null) {
                    arrayList.add(yhcVarJ2);
                }
            }
        }
        if (ih1VarE.a == 0) {
            y9e y9eVar3 = nglVar.c;
            d6l d6lVarC = wwk.c(i, w6lVar);
            y9eVar3.getClass();
            try {
                b6l b6lVar = (b6l) d6lVarC.l();
                w7l w7lVar = (w7l) d6lVarC.t().l();
                w7lVar.d(z);
                b6lVar.e(w7lVar);
                d6l d6lVar = (d6l) b6lVar.a();
                l7l l7lVar = (l7l) y9eVar3.t;
                if (j2 != j) {
                    h7l h7lVar = (h7l) l7lVar.l();
                    h7lVar.f(j2);
                    l7lVar = (l7l) h7lVar.a();
                }
                y9eVar3.Q(d6lVar, l7lVar);
            } catch (Throwable th) {
                nuk.i("BillingLogger", "Unable to log.", th);
            }
            ih1Var = ih1VarE;
        } else {
            ih1Var = ih1VarE;
            d(extras, ih1Var, i, w6lVar, j2, z);
        }
        nglVar.b.y(ih1Var, arrayList);
    }
}
