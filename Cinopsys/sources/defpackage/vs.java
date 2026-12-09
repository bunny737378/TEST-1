package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vs implements Runnable {
    public final /* synthetic */ byte q;

    public /* synthetic */ vs(byte b) {
        this.q = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.q) {
            case 0:
                p3a p3aVar = gt.f1;
                synchronized (p3aVar) {
                    int i = Build.VERSION.SDK_INT;
                    Object[] objArr = p3aVar.a;
                    int i2 = p3aVar.b;
                    Object[] objArr2 = 0;
                    if (i < 30) {
                        for (int i3 = 0; i3 < i2; i3++) {
                            final gt gtVar = (gt) objArr[i3];
                            boolean showLayoutBounds = gtVar.getShowLayoutBounds();
                            Class cls = gt.c1;
                            gtVar.setShowLayoutBounds(bn1.F());
                            if (showLayoutBounds != gtVar.getShowLayoutBounds()) {
                                final Object[] objArr3 = objArr2 == true ? 1 : 0;
                                gtVar.post(new Runnable() { // from class: ws
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b = objArr3;
                                        gt gtVar2 = gtVar;
                                        switch (b) {
                                            case 0:
                                                gt.m(gtVar2.getRoot());
                                                break;
                                            default:
                                                gt.m(gtVar2.getRoot());
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else {
                        for (int i4 = 0; i4 < i2; i4++) {
                            final gt gtVar2 = (gt) objArr[i4];
                            final byte b = 1;
                            gtVar2.post(new Runnable() { // from class: ws
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b2 = b;
                                    gt gtVar3 = gtVar2;
                                    switch (b2) {
                                        case 0:
                                            gt.m(gtVar3.getRoot());
                                            break;
                                        default:
                                            gt.m(gtVar3.getRoot());
                                            break;
                                    }
                                }
                            });
                        }
                    }
                }
                return;
            default:
                if8.b();
                return;
        }
    }
}
