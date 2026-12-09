package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class vo1 extends BroadcastReceiver {
    public final /* synthetic */ dg1 a;

    public vo1(dg1 dg1Var) {
        this.a = dg1Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        dg1 dg1Var = this.a;
        switch (dg1Var.g) {
            case 0:
                String action = intent.getAction();
                if (action != null) {
                    df8.e().a(eg1.a, "Received ".concat(action));
                    switch (action.hashCode()) {
                        case -1886648615:
                            if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                dg1Var.b(Boolean.FALSE);
                            }
                            break;
                        case -54942926:
                            if (action.equals("android.os.action.DISCHARGING")) {
                                dg1Var.b(Boolean.FALSE);
                            }
                            break;
                        case 948344062:
                            if (action.equals("android.os.action.CHARGING")) {
                                dg1Var.b(Boolean.TRUE);
                            }
                            break;
                        case 1019184907:
                            if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                dg1Var.b(Boolean.TRUE);
                            }
                            break;
                    }
                }
                break;
            case 1:
                if (intent.getAction() != null) {
                    df8.e().a(fg1.a, "Received " + intent.getAction());
                    String action2 = intent.getAction();
                    if (action2 != null) {
                        int iHashCode = action2.hashCode();
                        if (iHashCode == -1980154005) {
                            if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                dg1Var.b(Boolean.TRUE);
                            }
                            break;
                        } else if (iHashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                            dg1Var.b(Boolean.FALSE);
                            break;
                        }
                    }
                }
                break;
            default:
                if (intent.getAction() != null) {
                    df8.e().a(gag.a, "Received " + intent.getAction());
                    String action3 = intent.getAction();
                    if (action3 != null) {
                        int iHashCode2 = action3.hashCode();
                        if (iHashCode2 == -1181163412) {
                            if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                dg1Var.b(Boolean.FALSE);
                            }
                            break;
                        } else if (iHashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                            dg1Var.b(Boolean.TRUE);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
