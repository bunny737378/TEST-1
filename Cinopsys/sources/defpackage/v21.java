package defpackage;

import android.os.Process;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public abstract class v21 implements Runnable {
    public final /* synthetic */ byte q;

    public /* synthetic */ v21(byte b) {
        this.q = b;
    }

    public abstract v66 a();

    public abstract void b(v66 v66Var);

    public abstract void c(ujc ujcVar);

    public abstract void d();

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.q) {
            case 0:
                Process.setThreadPriority(10);
                d();
                break;
            default:
                try {
                    b(a());
                } catch (IOException e) {
                    ujc ujcVarE0 = as4.e0(e);
                    ayc.w(ujcVarE0);
                    c(ujcVarE0);
                    return;
                } catch (SecurityException e2) {
                    ujc ujcVarE1 = as4.e0(e2);
                    ayc.w(ujcVarE1);
                    c(ujcVarE1);
                    return;
                } catch (JSONException e3) {
                    ujc ujcVarE2 = as4.e0(e3);
                    ayc.w(ujcVarE2);
                    c(ujcVarE2);
                    return;
                } catch (wja e4) {
                    ujc ujcVarE3 = as4.e0(e4);
                    ayc.w(ujcVarE3);
                    c(ujcVarE3);
                    return;
                }
                break;
        }
    }
}
