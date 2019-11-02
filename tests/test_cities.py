import os
import sys
import unittest

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
sys.path.insert(0, os.path.join(ROOT, "src"))

from cities import cluster_cities, load_cities


class CityTest(unittest.TestCase):
    def test_density_and_labels(self):
        frame = load_cities(os.path.join(ROOT, "data", "cities.csv"))
        self.assertEqual(len(frame), 16)
        self.assertTrue((frame["density"] > 0).all())
        labels = list(cluster_cities(frame, 2, 1))
        self.assertEqual(len(labels), 16)
        self.assertEqual(set(labels), set([0, 1]))


if __name__ == "__main__":
    unittest.main()
