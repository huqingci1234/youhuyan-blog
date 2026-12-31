import tempfile
import unittest
from pathlib import Path

import prepare_media


class PrepareMediaPatchTest(unittest.TestCase):
    def test_patch_applies_to_destination_not_parent_worktree(self):
        with tempfile.TemporaryDirectory(dir=prepare_media.ROOT / '.dependencies') as work:
            work = Path(work)
            destination = work / 'media'
            destination.mkdir()
            (destination / 'build.gradle.kts').write_text('old\n', encoding='utf-8')

            patch = work / 'overlay.patch'
            patch.write_text(
                'diff --git a/build.gradle.kts b/build.gradle.kts\n'
                'index 0000000..0000000 100644\n'
                '--- a/build.gradle.kts\n'
                '+++ b/build.gradle.kts\n'
                '@@ -1 +1 @@\n'
                '-old\n'
                '+new\n',
                encoding='utf-8',
            )

            prepare_media.apply_patch(destination, patch)

            self.assertEqual((destination / 'build.gradle.kts').read_text(encoding='utf-8'), 'new\n')
            self.assertFalse((destination / '.git').exists())


if __name__ == '__main__':
    unittest.main()
