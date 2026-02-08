package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class dy {

    /* renamed from: a, reason: collision with root package name */
    private final bh f124a;
    private final de b;
    private final co c;
    private final ea d;
    private final com.google.android.play.core.assetpacks.internal.aq e;
    private final com.google.android.play.core.assetpacks.internal.aq f;

    dy(bh bhVar, com.google.android.play.core.assetpacks.internal.aq aqVar, de deVar, com.google.android.play.core.assetpacks.internal.aq aqVar2, co coVar, ea eaVar) {
        this.f124a = bhVar;
        this.e = aqVar;
        this.b = deVar;
        this.f = aqVar2;
        this.c = coVar;
        this.d = eaVar;
    }

    public final void a(final dw dwVar) {
        bh bhVar = this.f124a;
        String str = dwVar.l;
        int i = dwVar.f122a;
        long j = dwVar.b;
        File fileJ = bhVar.j(str, i, j);
        File fileL = bhVar.l(str, i, j);
        if (!fileJ.exists() || !fileL.exists()) {
            throw new ck(String.format("Cannot find pack files to move for pack %s.", dwVar.l), dwVar.k);
        }
        File fileH = this.f124a.h(dwVar.l, dwVar.f122a, dwVar.b);
        fileH.mkdirs();
        if (!fileJ.renameTo(fileH)) {
            throw new ck("Cannot move merged pack files to final location.", dwVar.k);
        }
        new File(this.f124a.h(dwVar.l, dwVar.f122a, dwVar.b), "merge.tmp").delete();
        File fileI = this.f124a.i(dwVar.l, dwVar.f122a, dwVar.b);
        fileI.mkdirs();
        if (!fileL.renameTo(fileI)) {
            throw new ck("Cannot move metadata files to final location.", dwVar.k);
        }
        try {
            this.d.b(dwVar.l, dwVar.f122a, dwVar.b, dwVar.c);
            ((Executor) this.f.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.dx
                @Override // java.lang.Runnable
                public final void run() {
                    this.f123a.b(dwVar);
                }
            });
            this.b.k(dwVar.l, dwVar.f122a, dwVar.b);
            this.c.c(dwVar.l);
            ((y) this.e.a()).h(dwVar.k, dwVar.l);
        } catch (IOException e) {
            throw new ck(String.format("Could not write asset pack version tag for pack %s: %s", dwVar.l, e.getMessage()), dwVar.k);
        }
    }

    final /* synthetic */ void b(dw dwVar) {
        this.f124a.B(dwVar.l, dwVar.f122a, dwVar.b);
    }
}
