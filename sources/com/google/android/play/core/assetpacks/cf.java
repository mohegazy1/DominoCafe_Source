package com.google.android.play.core.assetpacks;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SequenceInputStream;
import java.util.zip.GZIPInputStream;

/* compiled from: com.google.android.play:asset-delivery@@2.2.2 */
/* loaded from: classes2.dex */
final class cf {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.assetpacks.internal.o f82a = new com.google.android.play.core.assetpacks.internal.o("ExtractChunkTaskHandler");
    private final byte[] b = new byte[8192];
    private final bh c;
    private final co d;
    private final ea e;
    private final com.google.android.play.core.assetpacks.internal.aq f;
    private final com.google.android.play.core.assetpacks.internal.aq g;

    cf(bh bhVar, com.google.android.play.core.assetpacks.internal.aq aqVar, com.google.android.play.core.assetpacks.internal.aq aqVar2, co coVar, ea eaVar) {
        this.c = bhVar;
        this.f = aqVar;
        this.g = aqVar2;
        this.d = coVar;
        this.e = eaVar;
    }

    private final File b(ce ceVar) {
        File fileP = this.c.p(ceVar.l, ceVar.f81a, ceVar.b, ceVar.d);
        if (!fileP.exists()) {
            fileP.mkdirs();
        }
        return fileP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.play.core.assetpacks.em] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.io.InputStream] */
    public final void a(ce ceVar) throws Throwable {
        Throwable th;
        ?? r10;
        SequenceInputStream sequenceInputStream;
        SequenceInputStream sequenceInputStream2;
        int i;
        es esVarB;
        File fileC;
        long length;
        int iMin;
        int iMax;
        long j;
        bh bhVar = this.c;
        String str = ceVar.l;
        int i2 = ceVar.f81a;
        long j2 = ceVar.b;
        String str2 = ceVar.d;
        ?? emVar = new em(bhVar, str, i2, j2, str2);
        File fileO = bhVar.o(str, i2, j2, str2);
        if (!fileO.exists()) {
            fileO.mkdirs();
        }
        try {
            InputStream inputStream = ceVar.j;
            ?? gZIPInputStream = ceVar.e != 1 ? inputStream : new GZIPInputStream(inputStream, 8192);
            try {
                try {
                    if (ceVar.f > 0) {
                        el elVarB = emVar.b();
                        int iB = elVarB.b();
                        int i3 = ceVar.f;
                        if (iB != i3 - 1) {
                            throw new ck(String.format("Trying to resume with chunk number %s when previously processed chunk was number %s.", Integer.valueOf(i3), Integer.valueOf(elVarB.b())), ceVar.k);
                        }
                        int iA = elVarB.a();
                        try {
                            if (iA == 1) {
                                f82a.a("Resuming zip entry from last chunk during file %s.", elVarB.e());
                                File file = new File(elVarB.e());
                                if (!file.exists()) {
                                    throw new ck("Partial file specified in checkpoint does not exist. Corrupt directory.", ceVar.k);
                                }
                                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                                randomAccessFile.seek(elVarB.c());
                                long jD = elVarB.d();
                                while (true) {
                                    iMin = (int) Math.min(jD, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                                    iMax = Math.max(gZIPInputStream.read(this.b, 0, iMin), 0);
                                    if (iMax > 0) {
                                        randomAccessFile.write(this.b, 0, iMax);
                                    }
                                    j = jD - iMax;
                                    if (j <= 0 || iMax <= 0) {
                                        break;
                                    } else {
                                        jD = j;
                                    }
                                }
                                long length2 = randomAccessFile.length();
                                randomAccessFile.close();
                                if (iMax != iMin) {
                                    f82a.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                                    sequenceInputStream = gZIPInputStream;
                                    emVar.g(file.getCanonicalPath(), length2, j, ceVar.f);
                                }
                                sequenceInputStream = gZIPInputStream;
                                sequenceInputStream2 = sequenceInputStream;
                            } else if (iA == 2) {
                                f82a.a("Resuming zip entry from last chunk during local file header.", new Object[0]);
                                File fileM = this.c.m(ceVar.l, ceVar.f81a, ceVar.b, ceVar.d);
                                if (!fileM.exists()) {
                                    throw new ck("Checkpoint extension file not found.", ceVar.k);
                                }
                                sequenceInputStream = gZIPInputStream;
                                sequenceInputStream2 = new SequenceInputStream(new FileInputStream(fileM), gZIPInputStream);
                            } else {
                                if (iA != 3) {
                                    throw new ck(String.format("Slice checkpoint file corrupt. Unexpected FileExtractionStatus %s.", Integer.valueOf(elVarB.a())), ceVar.k);
                                }
                                f82a.a("Resuming central directory from last chunk.", new Object[0]);
                                emVar.d(gZIPInputStream, elVarB.c());
                                if (!ceVar.a()) {
                                    throw new ck("Chunk has ended twice during central directory. This should not be possible with chunk sizes of 50MB.", ceVar.k);
                                }
                                sequenceInputStream = gZIPInputStream;
                            }
                            sequenceInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = gZIPInputStream;
                            try {
                                r10.close();
                                throw th;
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                                throw th;
                            }
                        }
                    } else {
                        sequenceInputStream = gZIPInputStream;
                        sequenceInputStream2 = sequenceInputStream;
                    }
                    if (sequenceInputStream2 != null) {
                        bw bwVar = new bw(sequenceInputStream2);
                        File fileB = b(ceVar);
                        do {
                            esVarB = bwVar.b();
                            if (!esVarB.e() && !bwVar.c()) {
                                if (!esVarB.h() || esVarB.g()) {
                                    emVar.k(esVarB.f(), bwVar);
                                } else {
                                    emVar.j(esVarB.f());
                                    File file2 = new File(fileB, esVarB.c());
                                    file2.getParentFile().mkdirs();
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    int i4 = bwVar.read(this.b, 0, 8192);
                                    while (i4 > 0) {
                                        fileOutputStream.write(this.b, 0, i4);
                                        i4 = bwVar.read(this.b, 0, 8192);
                                    }
                                    fileOutputStream.close();
                                }
                            }
                            if (bwVar.d()) {
                                break;
                            }
                        } while (!bwVar.c());
                        if (bwVar.c()) {
                            f82a.a("Writing central directory metadata.", new Object[0]);
                            emVar.k(esVarB.f(), sequenceInputStream2);
                        }
                        if (!ceVar.a()) {
                            if (esVarB.e()) {
                                f82a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                emVar.h(esVarB.f(), ceVar.f);
                            } else if (bwVar.c()) {
                                f82a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                emVar.f(ceVar.f);
                            } else {
                                if (esVarB.a() == 0) {
                                    f82a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                    fileC = new File(b(ceVar), esVarB.c());
                                    length = esVarB.b() - bwVar.a();
                                    if (fileC.length() != length) {
                                        throw new ck("Partial file is of unexpected size.");
                                    }
                                } else {
                                    f82a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                    fileC = emVar.c();
                                    length = fileC.length();
                                }
                                emVar.g(fileC.getCanonicalPath(), length, bwVar.a(), ceVar.f);
                            }
                        }
                    }
                    sequenceInputStream.close();
                    if (ceVar.a()) {
                        try {
                            emVar.i(ceVar.f);
                        } catch (IOException e) {
                            f82a.b("Writing extraction finished checkpoint failed with %s.", e.getMessage());
                            throw new ck("Writing extraction finished checkpoint failed.", e, ceVar.k);
                        }
                    }
                    f82a.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(ceVar.f), ceVar.d, ceVar.l, Integer.valueOf(ceVar.k));
                    ((y) this.f.a()).g(ceVar.k, ceVar.l, ceVar.d, ceVar.f);
                    try {
                        ceVar.j.close();
                        i = 3;
                    } catch (IOException unused) {
                        i = 3;
                        f82a.e("Could not close file for chunk %s of slice %s of pack %s.", Integer.valueOf(ceVar.f), ceVar.d, ceVar.l);
                    }
                    if (ceVar.i == i) {
                        bb bbVar = (bb) this.g.a();
                        String str3 = ceVar.l;
                        long j3 = ceVar.h;
                        bbVar.d(AssetPackState.a(str3, 3, 0, j3, j3, this.d.b(str3, ceVar), 1, ceVar.c, this.e.a(ceVar.l)));
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    r10 = bhVar;
                    r10.close();
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                bhVar = gZIPInputStream;
            }
        } catch (IOException e2) {
            f82a.b("IOException during extraction %s.", e2.getMessage());
            throw new ck(String.format("Error extracting chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(ceVar.f), ceVar.d, ceVar.l, Integer.valueOf(ceVar.k)), e2, ceVar.k);
        }
    }
}
