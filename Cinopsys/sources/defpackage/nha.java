package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class nha implements Handler.Callback, ServiceConnection {
    public final Context q;
    public final Handler t;
    public final HashMap u = new HashMap();
    public HashSet v = new HashSet();

    public nha(Context context) {
        this.q = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.t = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(mha mhaVar) {
        boolean z;
        ArrayDeque arrayDeque = mhaVar.d;
        ComponentName componentName = mhaVar.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (mhaVar.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.q;
            boolean zBindService = context.bindService(component, this, 33);
            mhaVar.b = zBindService;
            if (zBindService) {
                mhaVar.e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = mhaVar.b;
        }
        if (!z || mhaVar.c == null) {
            b(mhaVar);
            return;
        }
        while (true) {
            kha khaVar = (kha) arrayDeque.peek();
            if (khaVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + khaVar);
                }
                khaVar.a(mhaVar.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(mhaVar);
    }

    public final void b(mha mhaVar) {
        ComponentName componentName = mhaVar.a;
        ArrayDeque arrayDeque = mhaVar.d;
        Handler handler = this.t;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = mhaVar.e;
        int i2 = i + 1;
        mhaVar.e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + mhaVar.e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        ur6 ur6Var = null;
        if (i == 0) {
            kha khaVar = (kha) message.obj;
            String string = Settings.Secure.getString(this.q.getContentResolver(), "enabled_notification_listeners");
            synchronized (oha.c) {
                if (string != null) {
                    if (!string.equals(oha.d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet2.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        oha.e = hashSet2;
                        oha.d = string;
                    }
                }
                hashSet = oha.e;
            }
            if (!hashSet.equals(this.v)) {
                this.v = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.q.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.u.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.u.put(componentName2, new mha(componentName2));
                    }
                }
                Iterator it = this.u.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        mha mhaVar = (mha) entry.getValue();
                        if (mhaVar.b) {
                            this.q.unbindService(this);
                            mhaVar.b = false;
                        }
                        mhaVar.c = null;
                        it.remove();
                    }
                }
            }
            for (mha mhaVar2 : this.u.values()) {
                mhaVar2.d.add(khaVar);
                a(mhaVar2);
            }
        } else if (i == 1) {
            lha lhaVar = (lha) message.obj;
            ComponentName componentName3 = lhaVar.a;
            IBinder iBinder = lhaVar.b;
            mha mhaVar3 = (mha) this.u.get(componentName3);
            if (mhaVar3 != null) {
                int i2 = tr6.f;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ur6.e);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ur6)) {
                        sr6 sr6Var = new sr6();
                        sr6Var.f = iBinder;
                        ur6Var = sr6Var;
                    } else {
                        ur6Var = (ur6) iInterfaceQueryLocalInterface;
                    }
                }
                mhaVar3.c = ur6Var;
                mhaVar3.e = 0;
                a(mhaVar3);
                return true;
            }
        } else if (i == 2) {
            mha mhaVar4 = (mha) this.u.get((ComponentName) message.obj);
            if (mhaVar4 != null) {
                if (mhaVar4.b) {
                    this.q.unbindService(this);
                    mhaVar4.b = false;
                }
                mhaVar4.c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            mha mhaVar5 = (mha) this.u.get((ComponentName) message.obj);
            if (mhaVar5 != null) {
                a(mhaVar5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.t.obtainMessage(1, new lha(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.t.obtainMessage(2, componentName).sendToTarget();
    }
}
